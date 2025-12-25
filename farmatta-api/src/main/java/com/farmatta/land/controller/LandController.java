package com.farmatta.land.controller;

import com.farmatta.common.response.ApiResponse;
import com.farmatta.land.model.LandPlot;
import com.farmatta.land.service.LandService;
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
@RequestMapping("/land")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
@Tag(name = "Land Management", description = "Land plot management APIs")
@SecurityRequirement(name = "Bearer Authentication")
public class LandController {

    private final LandService landService;

    @Operation(summary = "Add land plot", description = "Add a new land plot to the farmer's portfolio")
    @PostMapping
    public ResponseEntity<ApiResponse<LandPlot>> addLandPlot(@Valid @RequestBody LandPlot landPlot, 
                                                            @AuthenticationPrincipal User user) {
        LandPlot createdLand = landService.addLandPlot(landPlot, user);
        return ResponseEntity.ok(ApiResponse.success("Land plot added successfully", createdLand));
    }

    @Operation(summary = "Get all land plots", description = "Retrieve all land plots in the system")
    @GetMapping
    public ResponseEntity<ApiResponse<List<LandPlot>>> getAllLandPlots() {
        List<LandPlot> landPlots = landService.getAllLandPlots();
        return ResponseEntity.ok(ApiResponse.success("Land plots retrieved successfully", landPlots));
    }

    @Operation(summary = "Get my land plots", description = "Retrieve land plots belonging to the authenticated farmer")
    @GetMapping("/my-land")
    public ResponseEntity<ApiResponse<List<LandPlot>>> getMyLandPlots(@AuthenticationPrincipal User user) {
        List<LandPlot> landPlots = landService.getLandPlotsByFarmer(user);
        return ResponseEntity.ok(ApiResponse.success("My land plots retrieved successfully", landPlots));
    }

    @Operation(summary = "Get land plot by ID", description = "Retrieve a specific land plot")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LandPlot>> getLandPlotById(@PathVariable Long id) {
        LandPlot landPlot = landService.getLandPlotById(id);
        return ResponseEntity.ok(ApiResponse.success("Land plot retrieved successfully", landPlot));
    }

    @Operation(summary = "Update land plot", description = "Update an existing land plot's information")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LandPlot>> updateLandPlot(@PathVariable Long id, 
                                                               @Valid @RequestBody LandPlot landDetails) {
        LandPlot updatedLand = landService.updateLandPlot(id, landDetails);
        return ResponseEntity.ok(ApiResponse.success("Land plot updated successfully", updatedLand));
    }

    @Operation(summary = "Delete land plot", description = "Remove a land plot from the system")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteLandPlot(@PathVariable Long id) {
        landService.deleteLandPlot(id);
        return ResponseEntity.ok(ApiResponse.success("Land plot deleted successfully"));
    }
}
