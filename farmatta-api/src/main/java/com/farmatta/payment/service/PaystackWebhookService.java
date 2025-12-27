package com.farmatta.payment.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaystackWebhookService {

    private final PaymentService paymentService;
    private final ObjectMapper objectMapper;

    @Value("${paystack.secret.key}")
    private String paystackSecretKey;

    public void processWebhook(HttpServletRequest request, String payload) {
        try {
            String signature = request.getHeader("x-paystack-signature");
            
            if (!verifyWebhookSignature(payload, signature)) {
                log.error("Invalid webhook signature");
                throw new SecurityException("Invalid webhook signature");
            }

            JsonNode event = objectMapper.readTree(payload);
            String eventType = event.get("event").asText();
            JsonNode eventData = event.get("data");

            log.info("Processing Paystack webhook event: {}", eventType);

            switch (eventType) {
                case "charge.success":
                    handleSuccessfulCharge(eventData);
                    break;
                case "charge.failed":
                    handleFailedCharge(eventData);
                    break;
                case "transfer.success":
                    handleSuccessfulTransfer(eventData);
                    break;
                case "transfer.failed":
                    handleFailedTransfer(eventData);
                    break;
                default:
                    log.info("Unhandled webhook event type: {}", eventType);
            }

        } catch (Exception e) {
            log.error("Error processing webhook", e);
            throw new RuntimeException("Webhook processing failed", e);
        }
    }

    private void handleSuccessfulCharge(JsonNode chargeData) {
        String reference = chargeData.get("reference").asText();
        String status = chargeData.get("status").asText();
        
        log.info("Processing successful charge with reference: {}", reference);
        paymentService.updatePaymentStatus(reference, status);
    }

    private void handleFailedCharge(JsonNode chargeData) {
        String reference = chargeData.get("reference").asText();
        String status = chargeData.get("status").asText();
        
        log.info("Processing failed charge with reference: {}", reference);
        paymentService.updatePaymentStatus(reference, status);
    }

    private void handleSuccessfulTransfer(JsonNode transferData) {
        log.info("Transfer successful: {}", transferData.toString());
    }

    private void handleFailedTransfer(JsonNode transferData) {
        log.info("Transfer failed: {}", transferData.toString());
    }

    private boolean verifyWebhookSignature(String payload, String signature) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            md.update(paystackSecretKey.getBytes());
            byte[] digest = md.digest();
            
            StringBuilder hexString = new StringBuilder();
            for (byte b : digest) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            
            String expectedSignature = hexString.toString();
            return expectedSignature.equals(signature);
        } catch (Exception e) {
            log.error("Error verifying webhook signature", e);
            return false;
        }
    }
}
