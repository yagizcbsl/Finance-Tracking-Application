package com.finflow.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEvent {

    private String transactionId;
    private String userId;
    private String accountId;
    private String type; // INCOME, EXPENSE, TRANSFER
    private String category;
    private BigDecimal amount;
    private String currency;
    private LocalDateTime occurredAt;
}
