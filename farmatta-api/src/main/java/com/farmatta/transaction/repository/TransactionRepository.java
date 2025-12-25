package com.farmatta.transaction.repository;

import com.farmatta.transaction.model.Transaction;
import com.farmatta.transaction.model.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByBuyerId(Long buyerId);
    List<Transaction> findByFarmerId(Long farmerId);
    List<Transaction> findByStatus(TransactionStatus status);
    
    @Query("SELECT t FROM Transaction t WHERE t.buyer.id = :buyerId OR t.farmer.id = :userId")
    List<Transaction> findByUserId(@Param("buyerId") Long buyerId, @Param("userId") Long userId);
}
