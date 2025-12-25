package com.farmatta.land.model;

import com.farmatta.user.model.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;

@Entity
@Table(name = "land_plots")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LandPlot {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    @NotBlank
    private String location;
    
    @Column(nullable = false)
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal size;
    
    @Column(name = "soil_ph")
    private BigDecimal soilPH;
    
    private BigDecimal moisture;
    
    private String nutrients;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farmer_id", nullable = false)
    @NotNull
    private User farmer;
}
