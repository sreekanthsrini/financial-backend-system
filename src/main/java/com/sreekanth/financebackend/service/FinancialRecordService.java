package com.sreekanth.financebackend.service;

import com.sreekanth.financebackend.entity.FinancialRecord;
import com.sreekanth.financebackend.entity.RecordType;
import com.sreekanth.financebackend.repository.FinancialRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



import java.time.LocalDate;
import java.util.List;

@Service
public class FinancialRecordService {

    @Autowired
    private FinancialRecordRepository repository;

    // ===================== CRUD =====================

    // CREATE
    public FinancialRecord createRecord(FinancialRecord record) {
        return repository.save(record);
    }

    // GET ALL
    public List<FinancialRecord> getAllRecords() {
        return repository.findAll();
    }

    // GET BY ID
    public FinancialRecord getRecordById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    public FinancialRecord updateRecord(Long id, FinancialRecord updated) {
        FinancialRecord record = repository.findById(id).orElse(null);

        if (record != null) {
            record.setAmount(updated.getAmount());
            record.setType(updated.getType());
            record.setCategory(updated.getCategory());
            record.setDate(updated.getDate());
            record.setNote(updated.getNote());
            return repository.save(record);
        }

        return null;
    }

    // DELETE
    public void deleteRecord(Long id) {
        repository.deleteById(id);
    }

    // ===================== FILTERING =====================

    // FILTER BY TYPE (INCOME / EXPENSE)
    public List<FinancialRecord> getByType(RecordType type) {
        return repository.findByType(type);
    }

    // FILTER BY CATEGORY
    public List<FinancialRecord> getByCategory(String category) {
        return repository.findByCategory(category);
    }

    // FILTER BY DATE
    public List<FinancialRecord> getByDate(LocalDate date) {
        return repository.findByDate(date);
    }

    // TOTAL INCOME
public Double getTotalIncome() {
    Double income = repository.getTotalIncome();
    return income != null ? income : 0.0;
}

// TOTAL EXPENSE
public Double getTotalExpense() {
    Double expense = repository.getTotalExpense();
    return expense != null ? expense : 0.0;
}

// NET BALANCE
public Double getNetBalance() {
    return getTotalIncome() - getTotalExpense();
}

    
}