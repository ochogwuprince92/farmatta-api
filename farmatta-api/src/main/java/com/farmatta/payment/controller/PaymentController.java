package com.farmatta.payment.controller;

import com.farmatta.payment.dto.PaymentRequestDTO;
import com.farmatta.payment.dto.PaymentResponseDTO;
import com.farmatta.payment.dto.PaymentDetailDTO;
import com.farmatta.payment.dto.PaymentListResponseDTO;
import com.farmatta.payment.service.PaymentService;
import com.farmatta.payment.service.PaymentQueryService;
import com.farmatta.payment.service.PaystackWebhookService;
import com.farmatta.payment.model.PaymentStatus;
import com.farmatta.user.model.UserRole;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Payment Management", description = "APIs for managing payments with Stripe integration")
public class PaymentController {

    private final PaymentService paymentService;
    private final PaymentQueryService paymentQueryService;
    private final PaystackWebhookService paystackWebhookService;

    @PostMapping("/initiate")
    @PreAuthorize("hasAnyRole('BUYER', 'FARMER')")
    @Operation(summary = "Initiate payment for a transaction", description = "Creates a Paystack payment reference")
    public ResponseEntity<PaymentResponseDTO> initiatePayment(
            @Valid @RequestBody PaymentRequestDTO request,
            HttpServletRequest httpRequest) {
        
        log.info("Payment initiation request from user for transaction ID: {}", request.getTransactionId());
        
        PaymentResponseDTO response = paymentService.initiatePayment(request);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('BUYER', 'FARMER')")
    @Operation(summary = "Get payment details", description = "Retrieves payment information by payment ID")
    public ResponseEntity<PaymentResponseDTO> getPaymentDetails(@PathVariable UUID id) {
        
        log.info("Fetching payment details for payment ID: {}", id);
        
        PaymentResponseDTO response = paymentService.getPaymentDetails(id);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/full")
    @PreAuthorize("hasAnyRole('BUYER', 'FARMER')")
    @Operation(summary = "Get full payment details", description = "Retrieves complete payment information by payment ID")
    public ResponseEntity<PaymentDetailDTO> getPaymentFullDetails(@PathVariable UUID id) {
        
        log.info("Fetching full payment details for payment ID: {}", id);
        
        PaymentDetailDTO response = paymentService.getPaymentFullDetails(id);
        
        return ResponseEntity.ok(response);
    }

    @PostMapping("/webhook")
    @Operation(summary = "Paystack webhook endpoint", description = "Handles Paystack webhook events to update payment status")
    public ResponseEntity<String> handlePaystackWebhook(
            @RequestBody String payload,
            @RequestHeader("x-paystack-signature") String sigHeader,
            HttpServletRequest request) {
        
        log.info("Received Paystack webhook event");
        
        try {
            paystackWebhookService.processWebhook(request, payload);
            return ResponseEntity.ok("Webhook processed successfully");
        } catch (Exception e) {
            log.error("Error processing Paystack webhook: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Webhook processing failed");
        }
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('BUYER', 'FARMER')")
    @Operation(summary = "Get payments by status", description = "Retrieves paginated payments filtered by status")
    public ResponseEntity<PaymentListResponseDTO> getPaymentsByStatus(
            @PathVariable PaymentStatus status,
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size) {
        
        log.info("Fetching payments with status {} - page {}, size {}", status, page, size);
        
        PaymentListResponseDTO response = paymentQueryService.getPaymentsByStatus(status, page, size);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/transaction/{transactionId}")
    @PreAuthorize("hasAnyRole('BUYER', 'FARMER')")
    @Operation(summary = "Get payments by transaction", description = "Retrieves paginated payments for a specific transaction")
    public ResponseEntity<PaymentListResponseDTO> getPaymentsByTransaction(
            @PathVariable Long transactionId,
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size) {
        
        log.info("Fetching payments for transaction {} - page {}, size {}", transactionId, page, size);
        
        PaymentListResponseDTO response = paymentQueryService.getPaymentsByTransaction(transactionId, page, size);
        
        return ResponseEntity.ok(response);
    }
}
