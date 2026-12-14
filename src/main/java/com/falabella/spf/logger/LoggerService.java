package com.falabella.spf.logger;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.stereotype.Service;

@Service
@NoArgsConstructor
@AllArgsConstructor
public class LoggerService {
    private final Logger logger = LogManager.getLogger(LoggerService.class);
    @Autowired
    public ObjectMapper objectMapper;

    public void logInfo(String message) {
        logger.info(message);
    }

    public void logError(String message) {
        logger.error(message);
    }

    public void logWarning(String message) {
        String error = ThreadContext.get("error");
        error = error + "\n " + message;
        ThreadContext.put("error", error);
        logger.warn(message);
    }

    public void logWarnOnly(String message) {
        logger.warn(message);
    }

    public void logSuccess(String message) {
        logInfo(message);
    }

    public void logIncomingEventRequest(Message message, String printMessage) {
        clearLog();
        logPubSubHeaders(message.getHeaders());
        logInfo(printMessage);
    }

    public void logIncomingEventRequest(Message message, String printMessage, boolean logIncomingPayloadEnabled) {
        logIncomingEventRequest(message, printMessage);
        if (!logIncomingPayloadEnabled) {
            return;
        }

        Object payload = message.getPayload();
        if (payload == null) {
            logInfo("Incoming message payload: null");
            return;
        }

        String payloadAsString = payload.toString();
        int maxLength = 5000;
        if (payloadAsString.length() > maxLength) {
            payloadAsString = payloadAsString.substring(0, maxLength) + "... [truncated]";
        }
        logInfo("Incoming message payload: " + payloadAsString);
    }

    public void clearLog() {
        ThreadContext.clearAll();
    }

    private void logPubSubHeaders(MessageHeaders headers) {
        ThreadContext.put("eventId", headers.get("eventId").toString());
        ThreadContext.put("eventType", headers.get("eventType").toString());
        ThreadContext.put("commerce", headers.get("commerce").toString());
        ThreadContext.put("country", headers.get("country").toString());
        ThreadContext.put("version", headers.get("version").toString());
        ThreadContext.put("traceId", headers.get("x-b3-traceid").toString());
        ThreadContext.put("error", "");
        ThreadContext.put("panguiCode", "null");
        ThreadContext.put("panguiUserCode", "null");
        ThreadContext.put("id", "");
        ThreadContext.put("seller", "");
    }

    public void setPromotionData(String panguiCode, String panguiUsrCode, String promoId, String seller) {
        ThreadContext.put("panguiCode", panguiCode);
        ThreadContext.put("panguiUserCode", panguiUsrCode);
        ThreadContext.put("id", promoId);
        ThreadContext.put("seller", seller);
    }

    public void logPromotionData(String panguiCode, String panguiUsrCode, String promoId, String seller) {
        setPromotionData(panguiCode, panguiUsrCode, promoId, seller);
        logInfo(String.format("Processing started for code %s seller %s", panguiUsrCode, seller));
    }

    public PubSubLog getContext(String eventType) {
        String promoId = ThreadContext.get("id");
        String panguiCode = ThreadContext.get("panguiCode");
        String panguiUserCode = ThreadContext.get("panguiUserCode");
        String commerce = ThreadContext.get("commerce");
        String country = ThreadContext.get("country");
        String seller = ThreadContext.get("seller");
        String error = ThreadContext.get("error");

        return new PubSubLog(promoId, panguiCode, panguiUserCode, commerce, country, seller,
                eventType, error);
    }

    public String writeAsString(Object object) {
        String logString = "";
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            logString = objectMapper.writeValueAsString(object);

        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return logString;
    }
}

