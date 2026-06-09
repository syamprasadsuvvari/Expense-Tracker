package com.example.expensetracker.service;

import com.example.expensetracker.dto.request.ExpenseRequest;
import com.example.expensetracker.dto.response.ExpenseResponse;
import com.example.expensetracker.dto.response.MonthlySummaryResponse;
import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.entity.User;
import com.example.expensetracker.enums.Category;
import com.example.expensetracker.exception.ResourceNotFoundException;
import com.example.expensetracker.repository.ExpenseRepository;
import com.example.expensetracker.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public ExpenseService(ExpenseRepository expenseRepository, UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    private ExpenseResponse toResponse(Expense expense)
    {
        return new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getExpenseDate(),
                expense.getCategory(),
                expense.getDescription(),
                expense.getCreatedAt(),
                expense.getUser().getId()
        );
    }

    private List<ExpenseResponse> toResponseList(List<Expense> expenses)
    {
        List<ExpenseResponse> response = new ArrayList<>();
        for(Expense e:expenses)
        {
            ExpenseResponse temp = toResponse(e);

            response.add(temp);
        }
        return response;
    }


    public ExpenseResponse createExpense(ExpenseRequest request)
    {
        User user = userRepository.findById(request.userId())
                .orElseThrow(()-> new ResourceNotFoundException("User not found"));

        Expense expense = new Expense();

        expense.setTitle(request.title());
        expense.setAmount(request.amount());
        expense.setExpenseDate(request.expenseDate());
        expense.setCategory(request.category());
        expense.setDescription(request.description());
        expense.setCreatedAt(LocalDateTime.now());
        expense.setUser(user);

        Expense saved = expenseRepository.save(expense);

        return toResponse(saved);

    }

    public ExpenseResponse getExpenseById(Long id)
    {
        Expense expense = expenseRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Expense not found"));
        return toResponse(expense);
    }

    public List<ExpenseResponse> getAllExpenses()
    {
        List<Expense> expenses = expenseRepository.findAll();
        return toResponseList(expenses);
    }

    public List<ExpenseResponse> getExpensesByUserId(Long userId)
    {
        userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        List<Expense> expenses = expenseRepository.findByUserId(userId);
        return toResponseList(expenses);
    }


    public ExpenseResponse updateExpense(Long id,ExpenseRequest request)
    {
        Expense expense = expenseRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Expense not found"));

        if(!expense.getUser().getId().equals(request.userId()))
        {
            throw new IllegalArgumentException("Expense owner cannot be changed");
        }

        expense.setTitle(request.title());
        expense.setAmount(request.amount());
        expense.setExpenseDate(request.expenseDate());
        expense.setCategory(request.category());
        expense.setDescription(request.description());

        Expense saved = expenseRepository.save(expense);

        return toResponse(saved);
    }

    public void deleteExpense(Long id)
    {
        Expense expense = expenseRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Expense not found"));
        expenseRepository.delete(expense);
    }

    public List<ExpenseResponse> getExpensesByCategory(Category category)
    {
        List<Expense> available = expenseRepository.findByCategory(category);

        return toResponseList(available);
    }

    public List<ExpenseResponse> searchExpenses(String keyword)
    {
        List<Expense> expense = expenseRepository.findByTitleContainingIgnoreCase(keyword);
        return toResponseList(expense);
    }

    public List<ExpenseResponse> getExpensesByDateRange(LocalDate start, LocalDate end)
    {
        if(start.isAfter(end))
        {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }
        List<Expense> expense = expenseRepository.findByExpenseDateBetween(start,end);
        return toResponseList(expense);
    }

    public MonthlySummaryResponse getMonthlySummary(int month, int year)
    {
        if(month<1 || month>12) throw new IllegalArgumentException("Month must be between 1 and 12");

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        List<Expense> expenses = expenseRepository.findByExpenseDateBetween(start,end);
        BigDecimal amount= BigDecimal.ZERO;
        Map<Category,BigDecimal> m = new HashMap<>();

        for(Expense e:expenses)
        {
            amount=amount.add(e.getAmount());
            if(m.containsKey(e.getCategory()))
            {
                BigDecimal existing = m.get(e.getCategory());
                m.put(e.getCategory(),existing.add(e.getAmount()));
            }
            else
            {
                m.put(e.getCategory(),e.getAmount());
            }
        }
        return new MonthlySummaryResponse(amount,expenses.size(),m);
    }

    public Page<ExpenseResponse> getAllExpenses(int page, int size)
    {
        if(page < 0)
        {
            throw new IllegalArgumentException("Page number cannot be negative");
        }

        if(size <= 0)
        {
            throw new IllegalArgumentException("Page size must be greater than 0");
        }

        Pageable pageable = PageRequest.of(page, size);
        Page<Expense> expense = expenseRepository.findAll(pageable);

        Page<ExpenseResponse> response = expense.map(this::toResponse);

        return response;
    }
}