package com.ficohsa.salientes.infrastructure.batch.jobs;

import com.ficohsa.salientes.common.util.SimpleBatchMDC;
import com.ficohsa.salientes.domain.model.Transaction;
import com.ficohsa.salientes.domain.model.VisaFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class VisaFileGenerationJob {
    
    private static final Logger log = LoggerFactory.getLogger(VisaFileGenerationJob.class);
    private static final int CHUNK_SIZE = 10;
    
    @Bean
    public Job generateVisaFilesJob(
            JobRepository jobRepository,
            Step generateVisaFileStep,
            SimpleBatchMDC simpleBatchMDC) {  // ← INYECTA SimpleBatchMDC
            
        log.info("✅ CONFIGURANDO JOB: visaFileGenerationJob");

        return new JobBuilder("visaFileGenerationJob", jobRepository)
            .listener(simpleBatchMDC)  // ← USA el bean inyectado
            .start(generateVisaFileStep)
            .build();
    }
    
    @Bean
    public Step generateVisaFileStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            ItemReader<Transaction> transactionReader,
            ItemProcessor<Transaction, VisaFile> visaProcessor,
            ItemWriter<VisaFile> visaFileWriter) {
        
        log.info("✅ CONFIGURANDO STEP: generateVisaFileStep");
        
        return new StepBuilder("generateVisaFileStep", jobRepository)
            .<Transaction, VisaFile>chunk(CHUNK_SIZE)
            .reader(transactionReader)
            .processor(visaProcessor)
            .writer(visaFileWriter)
            .transactionManager(transactionManager)
            .build();
    }
}