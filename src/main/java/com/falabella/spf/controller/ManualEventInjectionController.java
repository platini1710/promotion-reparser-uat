package com.falabella.spf.controller;

import com.falabella.spf.JarvisToSpfProcessor;
import com.falabella.spf.logger.LoggerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/api/test")
public class ManualEventInjectionController {

    private static final LoggerService loggerService = new LoggerService();

    @Autowired
    private JarvisToSpfProcessor jarvisToSpfProcessor;


    @PostMapping("/full")
    public ResponseEntity<?> injectFullFromSeller(@RequestParam(name = "seller", defaultValue = "FACO") String seller) {
        try {

            loggerService.logInfo("Generando full promociones para  " + seller);
            jarvisToSpfProcessor.processFull();

            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "Full generado correctamente para seller: " + seller
            ));
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", ex.getMessage()
            ));
        }
    }

    @PostMapping("/promotion-from-file")
    public ResponseEntity<?> injectPromotionFromFile(@RequestParam(name = "filePath", defaultValue = "payload.json") String filePath) {
        try {
            // Solo se usa el nombre del archivo, sin carpetas ni "../"
            String fileName = Paths.get(filePath).getFileName().toString();
            String payload = new String(Files.readAllBytes(Paths.get(".").resolve(fileName)));
            String eventId = "manual-file-" + System.currentTimeMillis();

            Message<?> message = MessageBuilder
                    .withPayload(payload)
                    .setHeader("eventType", "promotionPublished")  // ← Cambiar aquí
                    .setHeader("eventId", eventId)
                    .build();

            loggerService.logInfo("Inyectando desde archivo: " + filePath);
            jarvisToSpfProcessor.processPromtionFromController(message);

            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "eventId", eventId,
                    "file", filePath
            ));
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", ex.getMessage()
            ));
        }
    }

    @PostMapping("/discount-list")
    public ResponseEntity<?> injectDiscountList(@RequestBody Map<String, String> request) {
        try {
            String payload = request.get("payload");
            String eventType = request.getOrDefault("eventType", "DL_UPDATED");
            String eventId = request.getOrDefault("eventId", "manual-dl-" + System.currentTimeMillis());
            String seller = request.getOrDefault("seller", "FAPE");

            if (payload == null || payload.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "error",
                        "message", "payload is required"
                ));
            }

            Message<?> message = MessageBuilder
                    .withPayload(payload)
                    .setHeader("event_type", eventType)
                    .setHeader("event_id", eventId)
                    .setHeader("seller", seller)
                    .build();

            loggerService.logInfo("=== INYECCIÓN MANUAL DE DISCOUNT LIST ===");
            loggerService.logInfo("eventId: " + eventId);
            loggerService.logInfo("eventType: " + eventType);
            loggerService.logInfo("seller: " + seller);
            loggerService.logInfo("payload (primeros 200 chars): " + payload.substring(0, Math.min(200, payload.length())));

            jarvisToSpfProcessor.processDl(message);

            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "eventId", eventId,
                    "eventType", eventType,
                    "seller", seller,
                    "message", "Discount List procesado correctamente"
            ));
        } catch (JsonProcessingException ex) {
            loggerService.logError("JsonProcessingException en inyección de DL: " + ex.getMessage());
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "errorType", "JSON_PARSING_ERROR",
                    "message", ex.getMessage()
            ));
        } catch (Exception ex) {
            loggerService.logError("Error en inyección de DL: " + ex.getMessage());
            ex.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "error",
                    "errorType", ex.getClass().getSimpleName(),
                    "message", ex.getMessage()
            ));
        }
    }

    @GetMapping("/health")
    public ResponseEntity<?> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "jarvis-spf-processor",
                "mode", "manual-injection-enabled",
                "timestamp", System.currentTimeMillis()
        ));
    }
}

