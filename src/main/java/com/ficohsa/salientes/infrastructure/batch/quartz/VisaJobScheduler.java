package com.ficohsa.salientes.infrastructure.batch.quartz;

import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.quartz.JobDetailFactoryBean;

@Configuration
public class VisaJobScheduler {
    
    @Bean
    public JobDetailFactoryBean visaFileGenerationJobDetail() {
        JobDetailFactoryBean jobDetailFactory = new JobDetailFactoryBean();
        jobDetailFactory.setJobClass(VisaQuartzJob.class);
        jobDetailFactory.setName("visaFileGenerationJob");
        jobDetailFactory.setDescription("Genera archivos Visa MT103 cada 30 minutos");
        jobDetailFactory.setDurability(true);
        return jobDetailFactory;
    }
    
    @Bean
    public Trigger visaFileGenerationTrigger() {
        return TriggerBuilder.newTrigger()
            .forJob(visaFileGenerationJobDetail().getObject())
            .withIdentity("visaFileGenerationTrigger")
            .withDescription("Trigger cada 30 minutos")
            .startNow()
            .withSchedule(org.quartz.CronScheduleBuilder
                .cronSchedule("0 */30 * * * ?"))  // Cada 30 minutos
            .build();
    }
}