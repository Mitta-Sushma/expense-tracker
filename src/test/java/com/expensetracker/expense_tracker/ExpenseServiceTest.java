package com.expensetracker.expense_tracker;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.expensetracker.expense_tracker.dto.ExpenseRequestDto;
import com.expensetracker.expense_tracker.dto.ExpenseResponseDto;
import com.expensetracker.expense_tracker.entity.Expense;
import com.expensetracker.expense_tracker.entity.User;
import com.expensetracker.expense_tracker.repository.ExpenseRepository;
import com.expensetracker.expense_tracker.repository.UserRepository;
import com.expensetracker.expense_tracker.service.ExpenseService;
import com.expensetracker.expense_tracker.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ExpenseServiceTest {

    @Mock
    private ExpenseRepository repository;
    @InjectMocks
    private ExpenseService service;
    @Mock
    private UserRepository userRepo;
    @Mock
    private ModelMapper modelMapper;

    @Test
    void testAddition(){
        int result=2+3;
        assertEquals(5,result);
    }
    @Test
    void shouldDeleteExpenseById() {

        Long id = 1L;

        Expense expense = new Expense();
        expense.setId(id);

        User user = new User();
        user.setUsername("sushma");

        expense.setUser(user);

        when(repository.findById(id))
                .thenReturn(Optional.of(expense));

        Authentication authentication = mock( Authentication.class);
        when(authentication.getName()).thenReturn("sushma");

        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);

        SecurityContextHolder.setContext(securityContext);

        service.deleteByid(id);

        verify(repository).delete(expense);
    }

    @Test
    void shouldSaveExpense(){
        Long userId=1L;
        ExpenseRequestDto requestDto =new ExpenseRequestDto();

        User user=new User();
        user.setId(userId);

        Expense expense=new Expense();
        expense.setUser(user);
        ExpenseResponseDto responseDto=new ExpenseResponseDto();

        when(userRepo.findById(userId)).thenReturn(Optional.of(user));
        when(modelMapper.map(requestDto,Expense.class)).thenReturn(expense);
        when(repository.save(expense)).thenReturn(expense);
        when(modelMapper.map(expense,ExpenseResponseDto.class)).thenReturn(responseDto);

        ExpenseResponseDto result= service.saveExpense(userId,requestDto);

        verify(repository).save(expense);
        assertEquals(userId,result.getUser_id());

    }

    @Test
    void shouldUpdateExpense(){
        Long id=1L;
        ExpenseRequestDto requestDto =new ExpenseRequestDto();

        Expense expense=new Expense();
        expense.setId(id);

        String username="sushma";
        User user=new User();

        user.setUsername(username) ;

        expense.setUser(user);

        ExpenseResponseDto responseDto =new ExpenseResponseDto();

        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("sushma");

        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);

        SecurityContextHolder.setContext(securityContext);

        when(repository.findById(id)).thenReturn(Optional.of(expense));
        doNothing().when(modelMapper).map(requestDto,expense);
        when(repository.save(expense)).thenReturn(expense);
        when(modelMapper.map(expense,ExpenseResponseDto.class)).thenReturn(responseDto);

        user.setId(1L);
        expense.setUser(user);

        ExpenseResponseDto result=service.updateExpense(id,requestDto);

        verify(repository).findById(id);
        verify(repository).save(expense);

        assertEquals(1L,result.getUser_id());
    }

    @Test
    void shouldGetExpenseByUSerId(){
        Long userid=1L;
        Pageable pageable= PageRequest.of(0,5);

        User user=new User();
        user.setId(userid);
        Expense expense=new Expense();
        expense.setUser(user);

        ExpenseResponseDto responseDto = new ExpenseResponseDto();
        Page<Expense> expensepage = new PageImpl<>(List.of(expense));

        when(repository.findByUserId(userid,pageable)).thenReturn(expensepage);
        when(modelMapper.map(expense,ExpenseResponseDto.class)).thenReturn(responseDto);
        responseDto.setUser_id(1L);

        Page<ExpenseResponseDto> result=service.getExpenseByUserId(userid,pageable);

        assertEquals(1L,result.getContent().get(0).getUser_id());
    }

    @Test
    void GetAllExpenses(){
        Long id=1L;
        String title="Food";
        String category="Lunch";
        Double amount=100.0;
        Double minAmount=50.0;
        Double maxAmount=200.0;
        Pageable pageable=PageRequest.of(0,5);

        Expense expense=new Expense();
        expense.setId(id);
        Page<Expense> expensepage=new PageImpl<>(List.of(expense));
        ExpenseResponseDto responseDto=new ExpenseResponseDto();

        when(repository.findAll(any(Specification.class),eq(pageable))).thenReturn(expensepage);
        when(modelMapper.map(expense,ExpenseResponseDto.class)).thenReturn(responseDto);

        responseDto.setId(id);
        Page<ExpenseResponseDto> result=service.getAllExpenses(id,title,category,amount,minAmount,maxAmount,pageable);

        verify(repository).findAll(any(Specification.class),eq(pageable));

        assertEquals(1L,result.getContent().get(0).getId());
    }
}
