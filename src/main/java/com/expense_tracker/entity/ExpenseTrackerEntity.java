package com.expense_tracker.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseTrackerEntity {
    @Id
    private String id;
    private LocalDate date;
    private String description;
    private double amount;
    private String category;

}
