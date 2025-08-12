package org.agrilink.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "produces")
@Data
public class Produce {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farmer_id", nullable = false)
    @JsonBackReference
    private Farmer farmer;
    
//    public String getFarmerName() {
//        return farmer != null ? farmer.getName() : null;
//    }
//
//    public String getFarmerLocation() {
//        return farmer != null ? farmer.getLocation() : null;
//    }

    @NotBlank(message = "Crop type is required")
    private String cropType;

    @NotNull(message = "Quantity is required")
    @DecimalMin(value = "0.1", message = "Quantity must be greater than 0")
    private Double quantity;

    @NotBlank(message = "Unit is required")
    private String unit; // kg, tonnes, quintals

    @Enumerated(EnumType.STRING)
    private QualityGrade qualityGrade;

    @NotNull(message = "Harvest date is required")
    private LocalDate harvestDate;

    private Double pricePerUnit;

    @Enumerated(EnumType.STRING)
    private ProduceStatus status = ProduceStatus.AVAILABLE;

    private String description;

    @Column(name = "created_at")
    private LocalDate createdAt = LocalDate.now();
    
    
    @Column(name = "farmer_name")
    private String farmerName;

    @Column(name = "farmer_location")
    private String farmerLocation;

//    @PrePersist
//    @PreUpdate
//    public void updateFarmerDetails() {
//        if (farmer != null) {
//            this.farmerName = farmer.getName();
//            this.farmerLocation = farmer.getLocation();
//        }
//    }
    
    
    public enum QualityGrade {
        A, B, C
    }

    public enum ProduceStatus {
        AVAILABLE, SOLD,RESERVED
    }
}
