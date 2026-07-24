package com.expensetracker.expense_tracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@Entity
@Table(name="expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY )
    private Long id;
    @NotBlank
    private String title;
    @NotNull
    private Double amount;
    @NotBlank
    private String category;
    private LocalDate date;

    @ManyToOne(fetch = FetchType.EAGER )
    @JoinColumn(name="user_id")
    private User user;

    public Expense() {
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
