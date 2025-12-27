package com.farmatta.payment.service;

import com.farmatta.payment.dto.PaymentListResponseDTO;
import com.farmatta.payment.model.Payment;
import com.farmatta.payment.model.PaymentStatus;
import com.farmatta.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentQueryService {

    private final PaymentRepository paymentRepository;

    @Transactional(readOnly = true)
    public PaymentListResponseDTO getPaymentsByStatus(PaymentStatus status, int page, int size) {
        log.info("Fetching payments with status {} - page {}, size {}", status, page, size);
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Payment> paymentPage = paymentRepository.findByStatus(status, pageable);
        
        List<PaymentListResponseDTO.PaymentSummaryDTO> paymentSummaries = paymentPage.getContent()
                .stream()
                .map(this::convertToSummary)
                .collect(Collectors.toList());
        
        return PaymentListResponseDTO.builder()
                .payments(paymentSummaries)
                .totalCount((int) paymentPage.getTotalElements())
                .currentPage(paymentPage.getNumber())
                .totalPages(paymentPage.getTotalPages())
                .lastUpdated(java.time.LocalDateTime.now())
                .build();
    }

    @Transactional(readOnly = true)
    public PaymentListResponseDTO getPaymentsByTransaction(Long transactionId, int page, int size) {
        log.info("Fetching payments for transaction {} - page {}, size {}", transactionId, page, size);
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Payment> paymentPage = paymentRepository.findByTransactionId(transactionId, pageable);
        
        List<PaymentListResponseDTO.PaymentSummaryDTO> paymentSummaries = paymentPage.getContent()
                .stream()
                .map(this::convertToSummary)
                .collect(Collectors.toList());
        
        return PaymentListResponseDTO.builder()
                .payments(paymentSummaries)
                .totalCount((int) paymentPage.getTotalElements())
                .currentPage(paymentPage.getNumber())
                .totalPages(paymentPage.getTotalPages())
                .lastUpdated(java.time.LocalDateTime.now())
                .build();
    }

    private PaymentListResponseDTO.PaymentSummaryDTO convertToSummary(Payment payment) {
        return PaymentListResponseDTO.PaymentSummaryDTO.builder()
                .paymentId(payment.getId().toString())
                .transactionId(payment.getTransaction().getId())
                .amount(payment.getAmount().doubleValue())
                .currency(payment.getCurrency())
                .status(payment.getStatus())
                .paymentMethod(payment.getPaymentMethod().name())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}
