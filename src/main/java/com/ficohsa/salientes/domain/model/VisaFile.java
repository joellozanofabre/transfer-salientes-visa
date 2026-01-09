package com.ficohsa.salientes.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Builder;

@Builder
public class VisaFile {
    private String fileId;
    private String fileName;
    private String content;
    private LocalDateTime generationDate;
    private int transactionCount;
    private BigDecimal totalAmount;
    private String status;
    
    // Constructores
    public VisaFile() {}
    
    public VisaFile(String fileId, String fileName, String content, 
                   LocalDateTime generationDate, int transactionCount, 
                   BigDecimal totalAmount, String status) {
        this.fileId = fileId;
        this.fileName = fileName;
        this.content = content;
        this.generationDate = generationDate;
        this.transactionCount = transactionCount;
        this.totalAmount = totalAmount;
        this.status = status;
    }
    
    // Getters y Setters manuales
    public String getFileId() { return fileId; }
    public void setFileId(String fileId) { this.fileId = fileId; }
    
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public LocalDateTime getGenerationDate() { return generationDate; }
    public void setGenerationDate(LocalDateTime generationDate) { this.generationDate = generationDate; }
    
    public int getTransactionCount() { return transactionCount; }
    public void setTransactionCount(int transactionCount) { this.transactionCount = transactionCount; }
    
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}