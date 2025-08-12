package org.agrilink.DTO;

import org.agrilink.Entity.Produce;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ProduceDTO {
	
    private Long id;
    private Long farmerId;
    
    @NotBlank(message = "Crop type is required")
    private String cropType;
    
    @NotNull(message = "Quantity is required")
    @DecimalMin(value = "0.1", message = "Quantity must be greater than 0")
    private Double quantity;
    
    @NotBlank(message = "Unit is required")
    private String unit;
    
    @NotNull(message = "Harvest date is required")
    //@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSX")
    private LocalDate harvestDate;
    
    private Double pricePerUnit;
    private Produce.ProduceStatus status;
    private Produce.QualityGrade qualityGrade;
    private String description;
    private String farmerName;
    private String farmerLocation;
    
    //private FarmerDTO farmerData;
    
//    public String getFarmerName() {
//        return farmerData != null ? farmerData.getName() : null;
//    }
//
//    public String getFarmerLocation() {
//        return farmerData != null ? farmerData.getLocation() : null;
//    }
    
}
