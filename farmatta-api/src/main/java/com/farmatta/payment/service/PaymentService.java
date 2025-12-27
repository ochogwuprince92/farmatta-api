package com.farmatta.payment.service;

import com.farmatta.payment.dto.PaymentRequestDTO;
import com.farmatta.payment.dto.PaymentResponseDTO;
import com.farmatta.payment.dto.PaymentDetailDTO;
import com.farmatta.payment.model.Payment;
import com.farmatta.payment.model.PaymentMethod;
import com.farmatta.payment.model.PaymentStatus;
import com.farmatta.payment.repository.PaymentRepository;
import com.farmatta.transaction.model.Transaction;
import com.farmatta.transaction.model.TransactionStatus;
import com.farmatta.transaction.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final TransactionRepository transactionRepository;

    @Value("${paystack.secret.key}")
    private String paystackSecretKey;

    @Transactional
    public PaymentResponseDTO initiatePayment(PaymentRequestDTO request) {
        log.info("Initiating payment for transaction ID: {}", request.getTransactionId());

        Transaction transaction = transactionRepository.findById(request.getTransactionId())
                .orElseThrow(() -> new EntityNotFoundException("Transaction not found with ID: " + request.getTransactionId()));

        if (transaction.getStatus() == TransactionStatus.COMPLETED) {
            throw new IllegalStateException("Transaction is already completed");
        }

        if (request.getAmount().compareTo(transaction.getAmount()) != 0) {
            throw new IllegalArgumentException("Payment amount does not match transaction amount");
        }

        Payment payment = Payment.builder()
                .transaction(transaction)
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status(PaymentStatus.PENDING)
                .paymentMethod(request.getPaymentMethod())
                .build();

        payment = paymentRepository.save(payment);

        String reference = generatePaystackReference(payment.getId());
        payment.setPaystackReference(reference);
        payment = paymentRepository.save(payment);

        log.info("Payment initiated successfully with reference: {}", reference);

        return PaymentResponseDTO.builder()
                .paymentId(payment.getId().toString())
                .transactionId(payment.getTransaction().getId())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .status(payment.getStatus())
                .paymentMethod(payment.getPaymentMethod().name())
                .reference(reference)
                .createdAt(payment.getCreatedAt())
                .build();
    }

    private String generatePaystackReference(UUID paymentId) {
        return "FARM_" + paymentId.toString().replace("-", "").substring(0, 12).toUpperCase();
    }

    @Transactional
    public void updatePaymentStatus(String reference, String status) {
        log.info("Updating payment status for reference: {} to status: {}", reference, status);

        Payment payment = paymentRepository.findByPaystackReference(reference)
                .orElseThrow(() -> new EntityNotFoundException("Payment not found with reference: " + reference));

        PaymentStatus newStatus = mapPaystackStatusToPaymentStatus(status);
        payment.setStatus(newStatus);
        payment = paymentRepository.save(payment);

        if (newStatus == PaymentStatus.SUCCESS) {
            payment.getTransaction().setStatus(TransactionStatus.COMPLETED);
            transactionRepository.save(payment.getTransaction());
            log.info("Transaction {} marked as completed", payment.getTransaction().getId());
        }
    }

    private PaymentStatus mapPaystackStatusToPaymentStatus(String paystackStatus) {
        return switch (paystackStatus.toLowerCase()) {
            case "success" -> PaymentStatus.SUCCESS;
            case "failed", "abandoned" -> PaymentStatus.FAILED;
            case "pending", "processing" -> PaymentStatus.PENDING;
            default -> PaymentStatus.PENDING;
        };
    }

    @Transactional(readOnly = true)
    public PaymentResponseDTO getPaymentDetails(UUID paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new EntityNotFoundException("Payment not found with ID: " + paymentId));

        return PaymentResponseDTO.builder()
                .paymentId(payment.getId().toString())
                .transactionId(payment.getTransaction().getId())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .status(payment.getStatus())
                .paymentMethod(payment.getPaymentMethod().name())
                .reference(payment.getPaystackReference())
                .createdAt(payment.getCreatedAt())
                .build();
    }

    @Transactional(readOnly = true)
    public PaymentDetailDTO getPaymentFullDetails(UUID paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new EntityNotFoundException("Payment not found with ID: " + paymentId));

        return PaymentDetailDTO.builder()
                .paymentId(payment.getId().toString())
                .transactionId(payment.getTransaction().getId())
                .buyerId(payment.getTransaction().getBuyer().getId())
                .farmerId(payment.getTransaction().getFarmer().getId())
                .listingId(payment.getTransaction().getListing().getId())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .status(payment.getStatus())
                .paymentMethod(payment.getPaymentMethod().name())
                .reference(payment.getPaystackReference())
                .createdAt(payment.getCreatedAt())
                .updatedAt(payment.getUpdatedAt())
                .build();
    }
}
