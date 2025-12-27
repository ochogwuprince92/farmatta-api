package com.farmatta.payment.repository;

import com.farmatta.payment.model.Payment;
import com.farmatta.payment.model.PaymentStatus;
import com.farmatta.transaction.model.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, UUID> {
    
    Optional<Payment> findByTransaction(Transaction transaction);
    
    List<Payment> findByTransactionId(Long transactionId);
    
    Page<Payment> findByTransactionId(Long transactionId, Pageable pageable);
    
    Optional<Payment> findByPaystackReference(String paystackReference);
    
    List<Payment> findByStatus(PaymentStatus status);
    
    Page<Payment> findByStatus(PaymentStatus status, Pageable pageable);
    
    List<Payment> findByTransactionIdAndStatus(Long transactionId, PaymentStatus status);
}
