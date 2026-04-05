package com.sreekanth.financebackend.controller;

import com.sreekanth.financebackend.entity.FinancialRecord;
import com.sreekanth.financebackend.entity.RecordType;
import com.sreekanth.financebackend.service.FinancialRecordService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

    @Autowired
    private FinancialRecordService service;

    // ================= ROLE CHECK =================
    private void checkAdmin(String role) {
        if (!role.equals("ADMIN")) {
            throw new RuntimeException("Access Denied: Admin only");
        }
    }

    // ================= CRUD =================

    // CREATE RECORD (ADMIN ONLY + VALIDATION)
    @PostMapping
    public FinancialRecord createRecord(@Valid @RequestBody FinancialRecord record,
                                        @RequestParam String role) {
        checkAdmin(role);
        return service.createRecord(record);
    }

    // GET ALL RECORDS (ALL ROLES)
    @GetMapping
    public List<FinancialRecord> getAllRecords(@RequestParam String role) {
        return service.getAllRecords();
    }

    // GET RECORD BY ID
    @GetMapping("/{id}")
    public FinancialRecord getRecord(@PathVariable Long id,
                                     @RequestParam String role) {
        return service.getRecordById(id);
    }

    // UPDATE RECORD (ADMIN ONLY + VALIDATION)
    @PutMapping("/{id}")
    public FinancialRecord updateRecord(@PathVariable Long id,
                                        @Valid @RequestBody FinancialRecord record,
                                        @RequestParam String role) {
        checkAdmin(role);
        return service.updateRecord(id, record);
    }

    // DELETE RECORD (ADMIN ONLY)
    @DeleteMapping("/{id}")
    public String deleteRecord(@PathVariable Long id,
                               @RequestParam String role) {
        checkAdmin(role);
        service.deleteRecord(id);
        return "Record deleted successfully";
    }

    // ================= FILTERING =================

    // FILTER BY TYPE
    @GetMapping("/type")
    public List<FinancialRecord> getByType(@RequestParam RecordType type) {
        return service.getByType(type);
    }

    // FILTER BY CATEGORY
    @GetMapping("/category")
    public List<FinancialRecord> getByCategory(@RequestParam String category) {
        return service.getByCategory(category);
    }

    // FILTER BY DATE
    @GetMapping("/date")
    public List<FinancialRecord> getByDate(@RequestParam String date) {
        return service.getByDate(LocalDate.parse(date));
    }

    // ================= DASHBOARD =================

    // TOTAL INCOME
    @GetMapping("/total-income")
    public Double getTotalIncome() {
        return service.getTotalIncome();
    }

    // TOTAL EXPENSE
    @GetMapping("/total-expense")
    public Double getTotalExpense() {
        return service.getTotalExpense();
    }

    // NET BALANCE
    @GetMapping("/net-balance")
    public Double getNetBalance() {
        return service.getNetBalance();
    }
}