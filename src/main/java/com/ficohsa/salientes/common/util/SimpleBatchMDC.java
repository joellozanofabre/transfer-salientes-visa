package com.ficohsa.salientes.common.util;


import org.slf4j.MDC;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

/**
 * Clase SIMPLE que agrega información a TODOS tus logs automáticamente.
 * 
 * Hace que todos los logs del mismo Job tengan:
 * - Mismo ID de ejecución
 * - Mismo cliente (FICOHSA)
 * - Mismo tipo de scheduler
 * 
 * Así puedes buscar/filtrar todos los logs de UNA ejecución específica.
 */
@Component
public class SimpleBatchMDC implements JobExecutionListener {
    
    @Override
    public void beforeJob(JobExecution jobExecution) {
        // ANTES de empezar el Job, agregamos info a los logs
        MDC.put("executionId", "JOB-" + jobExecution.getId());
        MDC.put("clientId", "FICOHSA");
        MDC.put("scheduler", "SPRING_BATCH");
    }
    
    @Override
    public void afterJob(JobExecution jobExecution) {
        // DESPUÉS del Job, limpiamos para no ocupar memoria
        MDC.clear();
    }
}