package com.farmatta.payment.dto;

import com.farmatta.payment.model.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDetailDTO {
    
    private String paymentId;
    private Long transactionId;
    private Long buyerId;
    private Long farmerId;
    private Long listingId;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;
    private String paymentMethod;
    private String reference;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
