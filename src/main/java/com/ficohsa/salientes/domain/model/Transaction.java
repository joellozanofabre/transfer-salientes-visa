package com.ficohsa.salientes.domain.model;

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
public class Transaction {
    private Long id;
    private String transactionId;
    private BigDecimal amount;
    private String currency;
    private String accountNumber;
    private String accountType;
    private LocalDateTime transactionDate;
    private String status;
    private String merchantName;
    private String merchantCountry;
    
    // Métodos de dominio
    public boolean isValidForVisa() {
        return "ACTIVE".equals(status) && 
               amount.compareTo(BigDecimal.ZERO) > 0 &&
               accountNumber != null && accountNumber.length() >= 10;
    }
}