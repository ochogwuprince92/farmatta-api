package com.farmatta.transaction.service;

import com.farmatta.marketplace.model.ListingStatus;
import com.farmatta.marketplace.model.MarketplaceListing;
import com.farmatta.marketplace.service.MarketplaceService;
import com.farmatta.transaction.model.Transaction;
import com.farmatta.transaction.model.TransactionStatus;
import com.farmatta.transaction.repository.TransactionRepository;
import com.farmatta.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final MarketplaceService marketplaceService;

    public Transaction initiateTransaction(MarketplaceListing listing, User buyer) {
        if (listing.getStatus() != ListingStatus.AVAILABLE) {
            throw new RuntimeException("Listing is not available");
        }

        Transaction transaction = Transaction.builder()
                .buyer(buyer)
                .farmer(listing.getCrop().getFarmer())
                .listing(listing)
                .amount(listing.getPrice())
                .status(TransactionStatus.PENDING)
                .build();

        transaction = transactionRepository.save(transaction);
        
        marketplaceService.markAsSold(listing.getId());
        
        return transaction;
    }

    public Transaction completeTransaction(Long transactionId) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        
        transaction.setStatus(TransactionStatus.COMPLETED);
        return transactionRepository.save(transaction);
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

    public List<Transaction> getTransactionsByBuyer(User buyer) {
        return transactionRepository.findByBuyerId(buyer.getId());
    }

    public List<Transaction> getTransactionsByFarmer(User farmer) {
        return transactionRepository.findByFarmerId(farmer.getId());
    }

    public List<Transaction> getTransactionsByUser(User user) {
        return transactionRepository.findByUserId(user.getId(), user.getId());
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public List<Transaction> getTransactionsByStatus(TransactionStatus status) {
        return transactionRepository.findByStatus(status);
    }
}
