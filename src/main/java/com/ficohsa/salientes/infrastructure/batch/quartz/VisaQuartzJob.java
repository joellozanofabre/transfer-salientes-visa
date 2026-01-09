package com.ficohsa.salientes.infrastructure.batch.quartz;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class VisaQuartzJob implements Job {
    
    // ELIMINA esta inyección si la tienes
    // @Autowired
    // private JobLauncher jobLauncher;
    
    @Autowired
    private ApplicationContext applicationContext;  // Para obtener JobLauncher
    
    @Override
    public void execute(JobExecutionContext context) {
        // Obtener JobLauncher del contexto
        JobLauncher jobLauncher = applicationContext.getBean(JobLauncher.class);
        // ... resto del código
    }
}