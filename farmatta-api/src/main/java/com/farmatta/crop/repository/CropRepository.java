package com.farmatta.crop.repository;

import com.farmatta.crop.model.Crop;
import com.farmatta.crop.model.CropType;
import com.farmatta.crop.model.HealthStatus;
import com.farmatta.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CropRepository extends JpaRepository<Crop, Long> {
    List<Crop> findByFarmer(User farmer);
    List<Crop> findByType(CropType type);
    List<Crop> findByHealthStatus(HealthStatus healthStatus);
    
    @Query("SELECT c FROM Crop c WHERE c.farmer = :farmer AND c.type = :type")
    List<Crop> findByFarmerAndType(@Param("farmer") User farmer, @Param("type") CropType type);
    
    @Query("SELECT c FROM Crop c WHERE c.farmer = :farmer AND c.healthStatus = :status")
    List<Crop> findByFarmerAndHealthStatus(@Param("farmer") User farmer, @Param("status") HealthStatus status);
}
