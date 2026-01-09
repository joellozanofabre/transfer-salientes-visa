package com.ficohsa.salientes.application.config;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class EnvironmentLog {
    
    public void logEnvironment(Environment env) {
    String profiles = String.join(",", env.getActiveProfiles());
        log.info("Aplicación Trasnferencias Salientes iniciada | Profile activo: {}", profiles);
    
    }

}
