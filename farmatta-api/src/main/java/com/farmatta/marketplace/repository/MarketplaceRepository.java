package com.farmatta.marketplace.repository;

import com.farmatta.marketplace.model.MarketplaceListing;
import com.farmatta.marketplace.model.ListingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarketplaceRepository extends JpaRepository<MarketplaceListing, Long> {
    List<MarketplaceListing> findByStatus(ListingStatus status);
    
    @Query("SELECT ml FROM MarketplaceListing ml WHERE ml.crop.farmer.id = :farmerId")
    List<MarketplaceListing> findByFarmerId(@Param("farmerId") Long farmerId);
    
    @Query("SELECT ml FROM MarketplaceListing ml WHERE ml.status = 'AVAILABLE'")
    List<MarketplaceListing> findAvailableListings();
}
