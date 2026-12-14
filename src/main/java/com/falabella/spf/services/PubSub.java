package com.falabella.spf.services;

import com.falabella.spf.config.PubSubConfig;
import com.falabella.spf.logger.LoggerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PubSub {

    private final static LoggerService loggerService = new LoggerService();
    @Value("${import.pubsub.enable-dashboard}")
    private String dashboardEnabled;


    @Autowired
    private PubSubConfig.PubsubOutboundGateway messagingGateway;

    public void postEvent(String message) throws JsonProcessingException {
        try {
            if (dashboardEnabled.equalsIgnoreCase("true")) {
                messagingGateway.sendToPubsub(message);
                loggerService.logInfo("Dashboard event sent successfully");
            }
        } catch (Error error) {
            System.out.println(error);
            loggerService.logInfo("Error while sending dashboard event." + error);
        }

    }
}
