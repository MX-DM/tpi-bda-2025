package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StartupLogger {

    @Value("${server.port:8080}")
    private int port;

    @Value("${server.servlet.context-path:}")
    private String contextPath;

    @PostConstruct
    public void logServiceUrl() {
        String ctx = (contextPath == null || contextPath.isBlank()) ? "" : contextPath;

        System.out.println("\n=======================================");
        System.out.println("   🚚 MS-LOGISTICA LEVANTADO OK");
        System.out.println("---------------------------------------");
        System.out.println("   URL: http://localhost:" + port + ctx);
        System.out.println("=======================================\n");
    }
}
