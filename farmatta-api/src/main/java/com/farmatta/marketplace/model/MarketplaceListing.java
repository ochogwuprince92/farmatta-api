package com.farmatta.marketplace.model;

import com.farmatta.crop.model.Crop;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "marketplace_listings")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MarketplaceListing {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "crop_id", nullable = false)
    @NotNull
    private Crop crop;
    
    @Column(nullable = false)
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal price;
    
    @Column(nullable = false)
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal quantity;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull
    private ListingStatus status;
}
