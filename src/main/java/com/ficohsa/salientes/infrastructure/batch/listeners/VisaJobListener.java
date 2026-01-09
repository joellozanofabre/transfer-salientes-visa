package com.ficohsa.salientes.infrastructure.batch.listeners;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class VisaJobListener implements JobExecutionListener {
    
    private static final Logger log = LoggerFactory.getLogger(VisaJobListener.class);
    private LocalDateTime startTime;
    
    @Override
    public void beforeJob(JobExecution jobExecution) {
//        MDC.put("correlationId", "JOB-" + UUID.randomUUID().toString().substring(0, 8));
        // Configurar MDC al inicio del job
        MDC.put("jobId", jobExecution.getJobId().toString());
        MDC.put("executionId", "JOB_" + jobExecution.getId());
        MDC.put("scheduler", "QUARTZ_BATCH");
        MDC.put("clientId", "FICOHSA NI");

        startTime = LocalDateTime.now();
        
        log.info("🚀 INICIANDO JOB: {} | Hora: {}", 
                jobExecution.getJobInstance().getJobName(),
                startTime);
    }
    
    @Override
    public void afterJob(JobExecution jobExecution) {
        LocalDateTime endTime = LocalDateTime.now();
        Duration duration = Duration.between(startTime, endTime);
        
        log.info("✅ JOB FINALIZADO: {} | Estado: {} | Duración: {}s | Leídos: {} | Escritos: {}",
                jobExecution.getJobInstance().getJobName(),
                jobExecution.getStatus(),
                duration.getSeconds(),
                jobExecution.getStepExecutions().stream()
                    .mapToLong(step -> step.getReadCount())
                    .sum(),
                jobExecution.getStepExecutions().stream()
                    .mapToLong(step -> step.getWriteCount())
                    .sum());
        
        MDC.clear();
    }
}