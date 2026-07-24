package com.expensetracker.expense_tracker.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.expensetracker.expense_tracker.dto.ExpenseRequestDto;
import com.expensetracker.expense_tracker.dto.ExpenseResponseDto;
import com.expensetracker.expense_tracker.entity.Expense;
import com.expensetracker.expense_tracker.entity.User;
import com.expensetracker.expense_tracker.exception.ExpenseNotfoundException;
import com.expensetracker.expense_tracker.repository.ExpenseRepository;
import com.expensetracker.expense_tracker.repository.UserRepository;
import com.expensetracker.expense_tracker.specification.ExpenseSpecification;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class ExpenseService {
    private final ExpenseRepository serviceRepository;
    private final ModelMapper modelmapper;
    private final UserRepository userRepository;

    private static final Logger logger=LoggerFactory.getLogger(ExpenseService.class);

    public ExpenseService(ExpenseRepository constructorRepository,ModelMapper modelmapper,UserRepository userRepository){
        this.serviceRepository =constructorRepository;
        this.modelmapper =modelmapper;
        this.userRepository =userRepository;
    }

    public ExpenseResponseDto saveExpense(Long userId,ExpenseRequestDto dto){
        logger.info("Creating Expense");
        User get_id= userRepository.findById(userId).orElseThrow();
        Expense expense = modelmapper.map(dto,Expense.class);
        expense.setUser(get_id);
        get_id.getExpenses().add(expense);
        Expense savedexpen=serviceRepository.save(expense);
        ExpenseResponseDto responseDto=modelmapper.map(savedexpen,ExpenseResponseDto.class);
        responseDto.setUser_id(savedexpen.getUser().getId());
        logger.info("Expense saved successsfully");
        return responseDto;
    }

    public void deleteByid(Long id) {
        logger.info("Deleting expense with id {}",id);
        Expense expense = serviceRepository.findById(id).orElseThrow();
        validateExpenseOwner(expense);
        serviceRepository.delete(expense);
        logger.info("Expense {} deleted successfully",id);
    }

    public Page<ExpenseResponseDto> getAllExpenses(Long id,String title,String category,Double amount,
                                                   Double minAmount,Double maxAmount,Pageable pageable) {
        Specification<Expense> specification= Specification.allOf();
        if(title!=null){
            specification=specification.and(ExpenseSpecification.hasTitle(title));
        }
        if(category!=null){
            specification=specification.and(ExpenseSpecification.hasCategory(category));
        }
        if(id!=null){
            specification=specification.and(ExpenseSpecification.hasId(id));
        }
        if(amount!=null){
            specification=specification.and(ExpenseSpecification.hasAmount(amount));
        }
        if(minAmount!=null){
            specification=specification.and(ExpenseSpecification.hasMinAmount(minAmount) );
        }
        if(maxAmount!=null){
            specification=specification.and(ExpenseSpecification.hasMaxAmount(maxAmount));
        }
        Page<Expense> savedallexpen=serviceRepository.findAll(specification,pageable);
        return savedallexpen.map(expen->modelmapper.map(expen,ExpenseResponseDto.class));
    }

    public ExpenseResponseDto updateExpense(Long id,ExpenseRequestDto expenserequestdto) {
        Expense expense=serviceRepository.findById(id).orElseThrow();
        validateExpenseOwner(expense);
        modelmapper.map(expenserequestdto,expense);
        Expense updateex=serviceRepository.save(expense);
        ExpenseResponseDto dto=modelmapper.map(updateex,ExpenseResponseDto.class);
        dto.setUser_id(expense.getUser().getId());
        logger.info("Expense {} updated successfully",id);
        return dto;
    }


    public Page<ExpenseResponseDto> getExpenseByUserId(Long userId, Pageable pageable) {
        Page<Expense> expenses=serviceRepository.findByUserId(userId,pageable);
        Page<ExpenseResponseDto> response=expenses.map(expense->{
            ExpenseResponseDto dto=modelmapper.map(expense,ExpenseResponseDto.class);
            dto.setUser_id(expense.getUser().getId());
            return dto;
        });
        return response;
    }


    //----------------
    private void validateExpenseOwner(Expense expense){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername=authentication.getName();
        boolean isAdmin=authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if(isAdmin){
            return;
        }
        if(!expense.getUser().getUsername().equals(currentUsername)){
            throw new AccessDeniedException("You are not allowed to access this expense.");
        }
    }
}
