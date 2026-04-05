package com.sreekanth.financebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "financial_records")
public class FinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Amount must not be null and must be positive
    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    // Type must not be null
    @NotNull(message = "Type is required")
    @Enumerated(EnumType.STRING)
    private RecordType type; // INCOME or EXPENSE

    // Category should not be empty
    @NotBlank(message = "Category cannot be empty")
    private String category;

    // Date must not be null
    @NotNull(message = "Date is required")
    private LocalDate date;

    // Optional field (no validation needed)
    private String note;
}