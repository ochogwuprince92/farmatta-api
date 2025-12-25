package com.farmatta.land.repository;

import com.farmatta.land.model.LandPlot;
import com.farmatta.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LandRepository extends JpaRepository<LandPlot, Long> {
    List<LandPlot> findByFarmer(User farmer);
    List<LandPlot> findByFarmerId(Long farmerId);
}
