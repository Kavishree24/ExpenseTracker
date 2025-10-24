package com.expense_tracker.repository;

import com.expense_tracker.entity.ExpenseTrackerEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ExpenseTrackerRepository extends MongoRepository<ExpenseTrackerEntity,String> {
}
