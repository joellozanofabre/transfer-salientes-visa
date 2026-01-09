package com.ficohsa.salientes.application.config;

import org.jboss.logging.MDC;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;


@Component

public class ProfileMDCInitializer {

    public ProfileMDCInitializer(Environment env) {
        String activeProfile = String.join(",", env.getActiveProfiles());
        MDC.put("profile", activeProfile);
    }


}
