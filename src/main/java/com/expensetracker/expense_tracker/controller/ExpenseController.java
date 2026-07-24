package com.expensetracker.expense_tracker.controller;


import com.expensetracker.expense_tracker.dto.ExpenseRequestDto;
import com.expensetracker.expense_tracker.dto.ExpenseResponseDto;
import com.expensetracker.expense_tracker.entity.Expense;
import com.expensetracker.expense_tracker.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
//@RequestMapping ("/user")
public class ExpenseController {

    private final ExpenseService controllService;

    public ExpenseController(ExpenseService constructorService){
        this.controllService = constructorService;
    }

    @GetMapping("/")
    public String home(){
        return "Expense Tracker API is running successfully! visit https://expense-tracker-m1sw.onrender.com/swagger-ui/index.html for API documentation.";
    }

    @PostMapping("/user/{userId}/expenses")
    public ResponseEntity<ExpenseResponseDto> addExpense(@PathVariable Long userId, @Valid @RequestBody ExpenseRequestDto dto){
        ExpenseResponseDto createexpense =controllService.saveExpense(userId,dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createexpense);
    }

    @GetMapping("/expenses")
    public ResponseEntity<Page<ExpenseResponseDto>> getAllExpenses(@RequestParam(required=false)Long id,
                                                                   @RequestParam(required=false)String title,
                                                                   @RequestParam(required=false)String category,
                                                                   @RequestParam(required=false)Double amount,
                                                                   @RequestParam(required=false)Double minAmount,
                                                                   @RequestParam(required=false)Double maxAmount,
                                                                   Pageable pageable){
        Page<ExpenseResponseDto> getAll=controllService.getAllExpenses(id,title,category,amount,minAmount,maxAmount,pageable);
        return ResponseEntity.status(HttpStatus.OK).body(getAll);
    }

    @GetMapping("/user/{userId}/expenses")
    public ResponseEntity<Page<ExpenseResponseDto>> getExpensesByUserId(@PathVariable Long userId,Pageable pageable){
        Page<ExpenseResponseDto> getexpensebyuser=controllService.getExpenseByUserId(userId,pageable);
        return ResponseEntity.status(HttpStatus.OK).body(getexpensebyuser);
    }

    @DeleteMapping ("/user/expenses/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<Void> deleteExpense(@PathVariable long id){
        controllService.deleteByid(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping ("/user/expenses/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<ExpenseResponseDto> updateExpense(@PathVariable Long id,@Valid @RequestBody  ExpenseRequestDto expenserequestdto){
        ExpenseResponseDto update=controllService.updateExpense(id,expenserequestdto);
        return ResponseEntity.status(HttpStatus.OK).body(update);
    }
}
