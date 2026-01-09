package com.ficohsa.salientes.infrastructure.batch.writers;

import com.ficohsa.salientes.domain.model.VisaFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class FileVisaWriter implements ItemWriter<VisaFile> {
    
    private static final Logger log = LoggerFactory.getLogger(FileVisaWriter.class);
    
    @Value("${app.visa.output.dir:./visa_files}")
    private String outputDir;
    
    @Override
    public void write(Chunk<? extends VisaFile> chunk) throws Exception {
        MDC.put("writer", "FILE_WRITER");
        AtomicInteger fileCount = new AtomicInteger(0);
        
        try {
            if (chunk.isEmpty()) {
                log.info("No hay archivos Visa para escribir");
                return;
            }
            
            // Crear directorio si no existe
            Path dirPath = Paths.get(outputDir);
            if (!Files.exists(dirPath)) {
                Files.createDirectories(dirPath);
                log.info("Directorio creado: {}", dirPath.toAbsolutePath());
            }
            
            // Escribir cada archivo
            chunk.forEach(visaFile -> {
                try {
                    String fileName = String.format("VISA_%s_%s.txt",
                        LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")),
                        visaFile.getFileId());
                    
                    Path filePath = dirPath.resolve(fileName);
                    
                    try (BufferedWriter writer = Files.newBufferedWriter(filePath, 
                            StandardOpenOption.CREATE, StandardOpenOption.WRITE)) {
                        writer.write(visaFile.getContent());
                        writer.newLine();
                        
                        fileCount.incrementAndGet();
                        log.info("✅ Archivo Visa generado: {} ({} bytes)", 
                                filePath.getFileName(), 
                                visaFile.getContent().length());
                    }
                } catch (Exception e) {
                    log.error("❌ Error escribiendo archivo Visa: {}", e.getMessage(), e);
                }
            });
            
            log.info("📁 Total archivos escritos: {} en {}", 
                    fileCount.get(), dirPath.toAbsolutePath());
                    
        } finally {
            MDC.remove("writer");
        }
    }
}