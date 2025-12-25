package com.farmatta.crop.controller;

import com.farmatta.common.response.ApiResponse;
import com.farmatta.crop.model.Crop;
import com.farmatta.crop.service.CropService;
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
@RequestMapping("/crops")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
@Tag(name = "Crop Management", description = "Crop management APIs")
@SecurityRequirement(name = "Bearer Authentication")
public class CropController {

    private final CropService cropService;

    @Operation(summary = "Create a new crop", description = "Add a new crop to the farmer's inventory")
    @PostMapping
    public ResponseEntity<ApiResponse<Crop>> createCrop(@Valid @RequestBody Crop crop, 
                                                       @AuthenticationPrincipal User user) {
        Crop createdCrop = cropService.createCrop(crop, user);
        return ResponseEntity.ok(ApiResponse.success("Crop created successfully", createdCrop));
    }

    @Operation(summary = "Get all crops", description = "Retrieve all crops in the system")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Crop>>> getAllCrops() {
        List<Crop> crops = cropService.getAllCrops();
        return ResponseEntity.ok(ApiResponse.success("Crops retrieved successfully", crops));
    }

    @Operation(summary = "Get my crops", description = "Retrieve crops belonging to the authenticated farmer")
    @GetMapping("/my-crops")
    public ResponseEntity<ApiResponse<List<Crop>>> getMyCrops(@AuthenticationPrincipal User user) {
        List<Crop> crops = cropService.getCropsByFarmer(user);
        return ResponseEntity.ok(ApiResponse.success("My crops retrieved successfully", crops));
    }

    @Operation(summary = "Get crop by ID", description = "Retrieve a specific crop by its ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Crop>> getCropById(@PathVariable Long id) {
        Crop crop = cropService.getCropById(id);
        return ResponseEntity.ok(ApiResponse.success("Crop retrieved successfully", crop));
    }

    @Operation(summary = "Update crop", description = "Update an existing crop's information")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Crop>> updateCrop(@PathVariable Long id, 
                                                         @Valid @RequestBody Crop cropDetails) {
        Crop updatedCrop = cropService.updateCrop(id, cropDetails);
        return ResponseEntity.ok(ApiResponse.success("Crop updated successfully", updatedCrop));
    }

    @Operation(summary = "Delete crop", description = "Remove a crop from the system")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCrop(@PathVariable Long id) {
        cropService.deleteCrop(id);
        return ResponseEntity.ok(ApiResponse.success("Crop deleted successfully"));
    }
}
