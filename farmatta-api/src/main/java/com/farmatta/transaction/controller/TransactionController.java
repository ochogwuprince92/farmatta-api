package com.farmatta.transaction.controller;

import com.farmatta.common.response.ApiResponse;
import com.farmatta.marketplace.model.MarketplaceListing;
import com.farmatta.marketplace.service.MarketplaceService;
import com.farmatta.transaction.model.Transaction;
import com.farmatta.transaction.service.TransactionService;
import com.farmatta.user.model.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
@Tag(name = "Transaction Management", description = "Transaction management APIs")
@SecurityRequirement(name = "Bearer Authentication")
public class TransactionController {

    private final TransactionService transactionService;
    private final MarketplaceService marketplaceService;

    @Operation(summary = "Initiate transaction", description = "Initiate a transaction for a marketplace listing")
    @PostMapping("/initiate/{listingId}")
    public ResponseEntity<ApiResponse<Transaction>> initiateTransaction(@PathVariable Long listingId,
                                                                       @AuthenticationPrincipal User buyer) {
        MarketplaceListing listing = marketplaceService.getListingById(listingId);
        Transaction transaction = transactionService.initiateTransaction(listing, buyer);
        return ResponseEntity.ok(ApiResponse.success("Transaction initiated successfully", transaction));
    }

    @Operation(summary = "Get all transactions", description = "Retrieve all transactions in the system")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Transaction>>> getAllTransactions() {
        List<Transaction> transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(ApiResponse.success("Transactions retrieved successfully", transactions));
    }

    @Operation(summary = "Get my transactions", description = "Retrieve transactions involving the authenticated user")
    @GetMapping("/my-transactions")
    public ResponseEntity<ApiResponse<List<Transaction>>> getMyTransactions(@AuthenticationPrincipal User user) {
        List<Transaction> transactions = transactionService.getTransactionsByUser(user);
        return ResponseEntity.ok(ApiResponse.success("My transactions retrieved successfully", transactions));
    }

    @Operation(summary = "Get buyer transactions", description = "Retrieve transactions where user is the buyer")
    @GetMapping("/buyer")
    public ResponseEntity<ApiResponse<List<Transaction>>> getBuyerTransactions(@AuthenticationPrincipal User buyer) {
        List<Transaction> transactions = transactionService.getTransactionsByBuyer(buyer);
        return ResponseEntity.ok(ApiResponse.success("Buyer transactions retrieved successfully", transactions));
    }

    @Operation(summary = "Get farmer transactions", description = "Retrieve transactions where user is the farmer")
    @GetMapping("/farmer")
    public ResponseEntity<ApiResponse<List<Transaction>>> getFarmerTransactions(@AuthenticationPrincipal User farmer) {
        List<Transaction> transactions = transactionService.getTransactionsByFarmer(farmer);
        return ResponseEntity.ok(ApiResponse.success("Farmer transactions retrieved successfully", transactions));
    }

    @Operation(summary = "Get transaction by ID", description = "Retrieve a specific transaction")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Transaction>> getTransactionById(@PathVariable Long id) {
        Transaction transaction = transactionService.getTransactionById(id);
        return ResponseEntity.ok(ApiResponse.success("Transaction retrieved successfully", transaction));
    }

    @Operation(summary = "Complete transaction", description = "Mark a transaction as completed")
    @PutMapping("/{id}/complete")
    public ResponseEntity<ApiResponse<Transaction>> completeTransaction(@PathVariable Long id) {
        Transaction transaction = transactionService.completeTransaction(id);
        return ResponseEntity.ok(ApiResponse.success("Transaction completed successfully", transaction));
    }
}
