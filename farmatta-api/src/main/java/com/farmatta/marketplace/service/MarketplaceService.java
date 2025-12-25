package com.farmatta.marketplace.service;

import com.farmatta.marketplace.model.ListingStatus;
import com.farmatta.marketplace.model.MarketplaceListing;
import com.farmatta.marketplace.repository.MarketplaceRepository;
import com.farmatta.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarketplaceService {

    private final MarketplaceRepository marketplaceRepository;

    public MarketplaceListing createListing(MarketplaceListing listing, User farmer) {
        listing.setStatus(ListingStatus.AVAILABLE);
        listing.getCrop().setFarmer(farmer);
        return marketplaceRepository.save(listing);
    }

    public MarketplaceListing updateListing(Long id, MarketplaceListing listingDetails) {
        MarketplaceListing listing = marketplaceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));
        
        listing.setPrice(listingDetails.getPrice());
        listing.setQuantity(listingDetails.getQuantity());
        listing.setStatus(listingDetails.getStatus());
        
        return marketplaceRepository.save(listing);
    }

    public MarketplaceListing getListingById(Long id) {
        return marketplaceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));
    }

    public List<MarketplaceListing> getListingsByFarmer(User farmer) {
        return marketplaceRepository.findByFarmerId(farmer.getId());
    }

    public List<MarketplaceListing> getAvailableListings() {
        return marketplaceRepository.findAvailableListings();
    }

    public List<MarketplaceListing> getAllListings() {
        return marketplaceRepository.findAll();
    }

    public void deleteListing(Long id) {
        MarketplaceListing listing = marketplaceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));
        marketplaceRepository.delete(listing);
    }

    public MarketplaceListing markAsSold(Long id) {
        MarketplaceListing listing = marketplaceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));
        listing.setStatus(ListingStatus.SOLD);
        return marketplaceRepository.save(listing);
    }
}
