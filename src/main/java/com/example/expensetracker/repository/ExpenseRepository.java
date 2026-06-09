package com.example.expensetracker.repository;

import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Long> {
    List<Expense> findByCategory(Category category);
    List<Expense> findByUserId(Long id);
    List<Expense> findByExpenseDateBetween(LocalDate start,LocalDate end);
    List<Expense> findByTitleContainingIgnoreCase(String keyword);
}
