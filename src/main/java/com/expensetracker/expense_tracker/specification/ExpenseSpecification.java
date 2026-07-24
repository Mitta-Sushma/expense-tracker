package com.expensetracker.expense_tracker.specification;

import com.expensetracker.expense_tracker.entity.Expense;
import org.springframework.data.jpa.domain.Specification;

public class ExpenseSpecification {
    public static Specification<Expense> hasCategory(String category){
        return (root, query, criteriaBuilder) ->criteriaBuilder.equal(root.get("category"),category);
    }
    public static Specification<Expense> hasAmount(Double amount){
        return (root, query, criteriaBuilder) ->criteriaBuilder.equal(root.get("amount"),amount);
    }
    public static Specification<Expense> hasMaxAmount(Double amount){
        return (root, query, criteriaBuilder) ->criteriaBuilder.lessThanOrEqualTo(root.get("amount"),amount);
    }
    public static Specification<Expense> hasMinAmount(Double amount){
        return (root, query, criteriaBuilder) ->criteriaBuilder.greaterThanOrEqualTo(root.get("amount"),amount);
    }
    public static Specification<Expense> hasTitle(String title){
        return (root, query, criteriaBuilder) ->criteriaBuilder.equal(root.get("title"),title);
    }
    public static Specification<Expense> hasId(Long id){
        return (root, query, criteriaBuilder) ->criteriaBuilder.equal(root.get("id"),id);
    }

}
