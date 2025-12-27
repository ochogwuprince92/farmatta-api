package com.farmatta.payment.dto;

import com.farmatta.payment.model.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentListResponseDTO {
    
    private List<PaymentSummaryDTO> payments;
    private int totalCount;
    private int currentPage;
    private int totalPages;
    private LocalDateTime lastUpdated;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PaymentSummaryDTO {
        private String paymentId;
        private Long transactionId;
        private Double amount;
        private String currency;
        private PaymentStatus status;
        private String paymentMethod;
        private LocalDateTime createdAt;
    }
}
