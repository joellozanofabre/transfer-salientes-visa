package com.ficohsa.salientes.infrastructure.batch.listeners;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class StepListener implements StepExecutionListener {
    
    private static final Logger log = LoggerFactory.getLogger(StepListener.class);
    
    @Override
    public void beforeStep(StepExecution stepExecution) {
        MDC.put("step", stepExecution.getStepName());
        log.info("📝 INICIANDO STEP: {}", stepExecution.getStepName());
    }
    
    @Override
    public ExitStatus afterStep(StepExecution stepExecution) {
        log.info("📊 STEP COMPLETADO: {} | Leídos: {} | Filtrados: {} | Escritos: {} | Errores: {}",
                stepExecution.getStepName(),
                stepExecution.getReadCount(),
                stepExecution.getFilterCount(),
                stepExecution.getWriteCount(),
                stepExecution.getRollbackCount());
        
        MDC.remove("step");
        return ExitStatus.COMPLETED;
    }
}