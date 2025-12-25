package com.farmatta.land.service;

import com.farmatta.land.model.LandPlot;
import com.farmatta.land.repository.LandRepository;
import com.farmatta.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LandService {

    private final LandRepository landRepository;

    public LandPlot addLandPlot(LandPlot landPlot, User farmer) {
        landPlot.setFarmer(farmer);
        return landRepository.save(landPlot);
    }

    public LandPlot updateLandPlot(Long id, LandPlot landDetails) {
        LandPlot landPlot = landRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Land plot not found"));
        
        landPlot.setLocation(landDetails.getLocation());
        landPlot.setSize(landDetails.getSize());
        landPlot.setSoilPH(landDetails.getSoilPH());
        landPlot.setMoisture(landDetails.getMoisture());
        landPlot.setNutrients(landDetails.getNutrients());
        
        return landRepository.save(landPlot);
    }

    public LandPlot getLandPlotById(Long id) {
        return landRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Land plot not found"));
    }

    public List<LandPlot> getLandPlotsByFarmer(User farmer) {
        return landRepository.findByFarmer(farmer);
    }

    public List<LandPlot> getAllLandPlots() {
        return landRepository.findAll();
    }

    public void deleteLandPlot(Long id) {
        LandPlot landPlot = landRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Land plot not found"));
        landRepository.delete(landPlot);
    }
}
