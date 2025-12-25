package com.farmatta.crop.service;

import com.farmatta.crop.model.Crop;
import com.farmatta.crop.model.CropType;
import com.farmatta.crop.model.GrowthStage;
import com.farmatta.crop.model.HealthStatus;
import com.farmatta.crop.repository.CropRepository;
import com.farmatta.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CropService {

    private final CropRepository cropRepository;

    public Crop createCrop(Crop crop, User farmer) {
        crop.setFarmer(farmer);
        return cropRepository.save(crop);
    }

    public Crop updateCrop(Long id, Crop cropDetails) {
        Crop crop = cropRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crop not found"));
        
        crop.setName(cropDetails.getName());
        crop.setType(cropDetails.getType());
        crop.setGrowthStage(cropDetails.getGrowthStage());
        crop.setHealthStatus(cropDetails.getHealthStatus());
        crop.setImageUrl(cropDetails.getImageUrl());
        
        return cropRepository.save(crop);
    }

    public Crop getCropById(Long id) {
        return cropRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crop not found"));
    }

    public List<Crop> getCropsByFarmer(User farmer) {
        return cropRepository.findByFarmer(farmer);
    }

    public List<Crop> getCropsByType(CropType type) {
        return cropRepository.findByType(type);
    }

    public List<Crop> getCropsByHealthStatus(HealthStatus healthStatus) {
        return cropRepository.findByHealthStatus(healthStatus);
    }

    public List<Crop> getAllCrops() {
        return cropRepository.findAll();
    }

    public void deleteCrop(Long id) {
        Crop crop = cropRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crop not found"));
        cropRepository.delete(crop);
    }
}
