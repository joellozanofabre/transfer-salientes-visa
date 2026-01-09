package com.ficohsa.salientes.application.service;

import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

@Service
public class VisaFileService {
    private static final Logger log = LoggerFactory.getLogger(VisaFileService.class);
    
    public void procesarPago(String pagoId, BigDecimal monto) {
        // 3. Contexto ESPECÍFICO para esta operación
        try (MDC.MDCCloseable pago = MDC.putCloseable("pagoId", pagoId);
             MDC.MDCCloseable valor = MDC.putCloseable("monto", monto.toString())) {
            
            // 4. Logs con contexto GLOBAL + ESPECÍFICO
            log.info("💳 PROCESANDO PAGO");
            
            //validarPago();
            //generarMT103();
            
            log.info("✅ PAGO COMPLETADO");
        }
        // 5. Se limpia AUTOMÁTICAMENTE (solo pagoId y monto)
        //    executionId, clientId, scheduler siguen ahí
    }
}