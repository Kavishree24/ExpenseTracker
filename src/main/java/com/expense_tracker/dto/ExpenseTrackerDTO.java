package com.expense_tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseTrackerDTO {
    private String id;
    private LocalDate date;
    private String description;
    private double amount;
    private String category;
}
