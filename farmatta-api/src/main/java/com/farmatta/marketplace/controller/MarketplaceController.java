package com.farmatta.marketplace.controller;

import com.farmatta.common.response.ApiResponse;
import com.farmatta.marketplace.model.MarketplaceListing;
import com.farmatta.marketplace.service.MarketplaceService;
import com.farmatta.user.model.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marketplace")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
@Tag(name = "Marketplace", description = "Marketplace listing management APIs")
@SecurityRequirement(name = "Bearer Authentication")
public class MarketplaceController {

    private final MarketplaceService marketplaceService;

    @Operation(summary = "Create marketplace listing", description = "Create a new listing for crops in the marketplace")
    @PostMapping
    public ResponseEntity<ApiResponse<MarketplaceListing>> createListing(@Valid @RequestBody MarketplaceListing listing,
                                                                        @AuthenticationPrincipal User user) {
        MarketplaceListing createdListing = marketplaceService.createListing(listing, user);
        return ResponseEntity.ok(ApiResponse.success("Listing created successfully", createdListing));
    }

    @Operation(summary = "Get all listings", description = "Retrieve all marketplace listings")
    @GetMapping
    public ResponseEntity<ApiResponse<List<MarketplaceListing>>> getAllListings() {
        List<MarketplaceListing> listings = marketplaceService.getAllListings();
        return ResponseEntity.ok(ApiResponse.success("Listings retrieved successfully", listings));
    }

    @Operation(summary = "Get available listings", description = "Retrieve all available listings for purchase")
    @GetMapping("/available")
    public ResponseEntity<ApiResponse<List<MarketplaceListing>>> getAvailableListings() {
        List<MarketplaceListing> listings = marketplaceService.getAvailableListings();
        return ResponseEntity.ok(ApiResponse.success("Available listings retrieved successfully", listings));
    }

    @Operation(summary = "Get my listings", description = "Retrieve listings created by the authenticated farmer")
    @GetMapping("/my-listings")
    public ResponseEntity<ApiResponse<List<MarketplaceListing>>> getMyListings(@AuthenticationPrincipal User user) {
        List<MarketplaceListing> listings = marketplaceService.getListingsByFarmer(user);
        return ResponseEntity.ok(ApiResponse.success("My listings retrieved successfully", listings));
    }

    @Operation(summary = "Get listing by ID", description = "Retrieve a specific marketplace listing")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MarketplaceListing>> getListingById(@PathVariable Long id) {
        MarketplaceListing listing = marketplaceService.getListingById(id);
        return ResponseEntity.ok(ApiResponse.success("Listing retrieved successfully", listing));
    }

    @Operation(summary = "Update listing", description = "Update an existing marketplace listing")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<MarketplaceListing>> updateListing(@PathVariable Long id,
                                                                       @Valid @RequestBody MarketplaceListing listingDetails) {
        MarketplaceListing updatedListing = marketplaceService.updateListing(id, listingDetails);
        return ResponseEntity.ok(ApiResponse.success("Listing updated successfully", updatedListing));
    }

    @Operation(summary = "Mark listing as sold", description = "Mark a listing as sold when purchased")
    @PutMapping("/{id}/mark-sold")
    public ResponseEntity<ApiResponse<MarketplaceListing>> markAsSold(@PathVariable Long id) {
        MarketplaceListing listing = marketplaceService.markAsSold(id);
        return ResponseEntity.ok(ApiResponse.success("Listing marked as sold", listing));
    }

    @Operation(summary = "Delete listing", description = "Remove a marketplace listing")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteListing(@PathVariable Long id) {
        marketplaceService.deleteListing(id);
        return ResponseEntity.ok(ApiResponse.success("Listing deleted successfully"));
    }
}
