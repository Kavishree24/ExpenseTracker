package com.expense_tracker.controller;

import com.expense_tracker.dto.ExpenseTrackerDTO;
import com.expense_tracker.service.ExpenseTrackerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/expenseTracker")
public class ExpenseTrackerController {
    private final ExpenseTrackerService expenseTrackerService;

    @PostMapping("/add")
    public ExpenseTrackerDTO add(@RequestBody ExpenseTrackerDTO expenseTrackerDTO) {
        return expenseTrackerService.add(expenseTrackerDTO);
    }

    @PutMapping("/update/{id}")
    public ExpenseTrackerDTO update(@PathVariable String id, @RequestBody ExpenseTrackerDTO expenseTrackerDTO) {
        return expenseTrackerService.update(id, expenseTrackerDTO);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        return expenseTrackerService.delete(id);
    }

    @GetMapping("/getAll")
    public List<ExpenseTrackerDTO> getAll() {
        return expenseTrackerService.getAll();
    }

    @GetMapping("/getSummary")
    public String getSummary() {
        double total = expenseTrackerService.get_summary();
        return "total expenses: $" + total;
    }
    //public double getSummary(){
    //  return expenseTrackerService.get_summary();
//}
    @GetMapping("/getMonthlySummary/{month}")
    public String getMonthlySummay(@PathVariable int month){
        double total = expenseTrackerService.get_monthlyTotal(month);
        return "Monthly total for" + month + "is $" + total ;
    }
}
