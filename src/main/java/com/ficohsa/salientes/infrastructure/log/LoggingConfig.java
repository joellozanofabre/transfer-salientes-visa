package com.ficohsa.salientes.infrastructure.log;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

@Component
public class LoggingConfig implements ApplicationListener<ContextRefreshedEvent> {
    
    private static final Logger log = LogManager.getLogger(LoggingConfig.class);
    
    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        log.info("✅ Log4j2 está funcionando correctamente");
        log.debug("🔍 Este es un mensaje DEBUG");
        
        // ELIMINA este código que causa el error:
        // LoggerContext context = (LoggerContext) LogManager.getContext(false);
        // Configuration config = context.getConfiguration();
    }
}