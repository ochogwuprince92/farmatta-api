package com.farmatta.crop.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "crop_care_activities")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CropCareActivity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull
    private CareActivityType type;
    
    @Column(name = "scheduled_date")
    @NotNull
    private LocalDateTime scheduledDate;
    
    private String notes;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "crop_id", nullable = false)
    @NotNull
    private Crop crop;
}
