package com.expense_tracker.service;

import com.expense_tracker.dto.ExpenseTrackerDTO;
import com.expense_tracker.entity.ExpenseTrackerEntity;
import com.expense_tracker.repository.ExpenseTrackerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseTrackerService {
    private final ExpenseTrackerRepository expenseTrackerRepository;

    public ExpenseTrackerDTO add(ExpenseTrackerDTO expenseTrackerDTO){
        ExpenseTrackerEntity expenseTrackerEntity = ExpenseTrackerEntity.builder()
                .id(expenseTrackerDTO.getId())
                .date(LocalDate.now())
                .description(expenseTrackerDTO.getDescription())
                .amount(expenseTrackerDTO.getAmount())
                .category(expenseTrackerDTO.getCategory())
                .build();
        expenseTrackerRepository.save(expenseTrackerEntity);
        return ExpenseTrackerDTO.builder()
                .id(expenseTrackerEntity.getId())
                .date(LocalDate.now())
                .description(expenseTrackerEntity.getDescription())
                .amount(expenseTrackerEntity.getAmount())
                .category(expenseTrackerEntity.getCategory())
                .build();
    }

    public ExpenseTrackerDTO update(String id, ExpenseTrackerDTO expenseTrackerDTO){
        ExpenseTrackerEntity expenseTrackerEntity = expenseTrackerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        expenseTrackerEntity.setDescription(expenseTrackerDTO.getDescription());
        expenseTrackerEntity.setAmount(expenseTrackerDTO.getAmount());
        expenseTrackerEntity.setCategory(expenseTrackerDTO.getCategory());
        expenseTrackerRepository.save(expenseTrackerEntity);
        return ExpenseTrackerDTO.builder()
                .id(expenseTrackerEntity.getId())
                .date(LocalDate.now())
                .description(expenseTrackerEntity.getDescription())
                .amount(expenseTrackerEntity.getAmount())
                .category(expenseTrackerEntity.getCategory())
                .build();
    }

    public String delete(String id){
        ExpenseTrackerEntity expenseTrackerEntity =expenseTrackerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found"));
        expenseTrackerRepository.delete(expenseTrackerEntity);
        return "deleted successfully";
    }

    public List<ExpenseTrackerDTO> getAll(){
        List<ExpenseTrackerEntity> expenseTrackerEntities = expenseTrackerRepository.findAll();
        List<ExpenseTrackerDTO> expenseTrackerDTOS = new ArrayList<>();
        for(ExpenseTrackerEntity expenseTrackerEntity : expenseTrackerEntities){
            ExpenseTrackerDTO expenseTrackerDTO = ExpenseTrackerDTO.builder()
                    .id(expenseTrackerEntity.getId())
                    .date(LocalDate.now())
                    .description(expenseTrackerEntity.getDescription())
                    .amount(expenseTrackerEntity.getAmount())
                    .category(expenseTrackerEntity.getCategory())
                    .build();
            expenseTrackerDTOS.add(expenseTrackerDTO);
        }
        return expenseTrackerDTOS;
    }

    public double get_summary(){
        List<ExpenseTrackerEntity> expenseTrackerEntities = expenseTrackerRepository.findAll();
        double total = 0.0;
        for(ExpenseTrackerEntity expenseTrackerEntity : expenseTrackerEntities){
            total += expenseTrackerEntity.getAmount(); //total = total + expenseTrackerEntity.getAmount();

        }
        return total;
    }

    public double get_monthlyTotal(int month){
        List<ExpenseTrackerEntity> expenseTrackerEntities = expenseTrackerRepository.findAll();
        double total = 0.0;
        for(ExpenseTrackerEntity expenseTrackerEntity : expenseTrackerEntities){
           if(expenseTrackerEntity.getDate() != null && expenseTrackerEntity.getDate().getMonthValue() == month){
               total += expenseTrackerEntity.getAmount();
           }
        }
        return total;
    }
}
