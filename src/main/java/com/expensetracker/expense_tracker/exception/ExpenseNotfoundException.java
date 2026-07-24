package com.expensetracker.expense_tracker.exception;

public class ExpenseNotfoundException extends RuntimeException{
    public ExpenseNotfoundException(String message){
        super(message);
    }
}
