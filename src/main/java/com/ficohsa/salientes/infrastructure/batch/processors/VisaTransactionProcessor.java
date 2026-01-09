package com.ficohsa.salientes.infrastructure.batch.processors;

import com.ficohsa.salientes.domain.model.Transaction;
import com.ficohsa.salientes.domain.model.VisaFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class VisaTransactionProcessor implements ItemProcessor<Transaction, VisaFile> {
    
    private static final Logger log = LoggerFactory.getLogger(VisaTransactionProcessor.class);
    private int processedCount = 0;
    private BigDecimal totalAmount = BigDecimal.ZERO;
    
    @Override
    public VisaFile process(Transaction transaction) {
        MDC.put("processor", "VISA_TRANSFORM");
        
        try {
            // Validar transacción
            if (!transaction.isValidForVisa()) {
                log.warn("Transacción {} no válida para Visa", transaction.getTransactionId());
                return null; // Skip this item
            }
            
            // Transformar a formato Visa MT103
            String visaContent = transformToVisaMT103(transaction);
            
            processedCount++;
            totalAmount = totalAmount.add(transaction.getAmount());
            
            log.debug("Procesada transacción: {} - ${}", 
                     transaction.getTransactionId(), transaction.getAmount());
            
            return VisaFile.builder()
                .fileId("VISA-" + UUID.randomUUID().toString().substring(0, 8))
                .fileName(generateFileName())
                .content(visaContent)
                .generationDate(LocalDateTime.now())
                .transactionCount(1)
                .totalAmount(transaction.getAmount())
                .status("PROCESSED")
                .build();
                
        } finally {
            MDC.remove("processor");
        }
    }
    
    private String transformToVisaMT103(Transaction transaction) {
        // Formato MT103 simplificado
        return String.format("MT103|%s|%s|%s|%s|%s|%s",
            transaction.getTransactionId(),
            transaction.getAmount(),
            transaction.getCurrency(),
            transaction.getAccountNumber(),
            transaction.getMerchantName(),
            LocalDateTime.now());
    }
    
    private String generateFileName() {
        return String.format("VISA_%s_%d.txt", 
            LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")),
            System.currentTimeMillis() % 1000);
    }
}