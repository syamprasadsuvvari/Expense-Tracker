package com.example.expensetracker.controller;

import com.example.expensetracker.dto.request.ExpenseRequest;
import com.example.expensetracker.dto.response.ExpenseResponse;
import com.example.expensetracker.dto.response.MonthlySummaryResponse;
import com.example.expensetracker.enums.Category;
import com.example.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExpenseResponse createExpense(@Valid @RequestBody ExpenseRequest request)
    {
        return expenseService.createExpense(request);
    }

    @GetMapping("/{id}")
    public ExpenseResponse getExpenseById(@Positive @PathVariable Long id)
    {
        return expenseService.getExpenseById(id);
    }

    @GetMapping()
    public List<ExpenseResponse> getAllExpenses()
    {
        return expenseService.getAllExpenses();
    }

    @GetMapping("/user/{userId}")
    public List<ExpenseResponse> getExpensesByUserId(@Positive @PathVariable Long userId)
    {
        return expenseService.getExpensesByUserId(userId);
    }

    @PutMapping("/{id}")
    public ExpenseResponse updateExpense(@Positive @PathVariable Long id,@Valid @RequestBody ExpenseRequest request)
    {
        return expenseService.updateExpense(id,request);
    }

    @DeleteMapping("/{id}")
    public void deleteExpense(@Positive @PathVariable Long id)
    {
        expenseService.deleteExpense(id);
    }

    @GetMapping("/category/{category}")
    public List<ExpenseResponse> getExpenseByCategory(@PathVariable Category category)
    {
        return expenseService.getExpensesByCategory(category);
    }

    @GetMapping("/search")
    public List<ExpenseResponse> searchExpenses(@RequestParam String keyword)
    {
        return expenseService.searchExpenses(keyword);
    }

    @GetMapping("/date-range")
    public List<ExpenseResponse> getExpensesByDateRange(@RequestParam LocalDate start, @RequestParam LocalDate end)
    {
        return expenseService.getExpensesByDateRange(start,end);
    }

    @GetMapping("/summary")
    public MonthlySummaryResponse getMonthlySummary(@RequestParam int month, @RequestParam int year)
    {
        return expenseService.getMonthlySummary(month, year);
    }

    @GetMapping("/paged")
    public Page<ExpenseResponse> getAllExpenses(@RequestParam int page, @RequestParam int size)
    {
        return expenseService.getAllExpenses(page,size);
    }
}
