package org.agrilink.Entity;

import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//import org.agrilink.Entity.Buyer.BuyerType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "crop_calander")
@Data
public class CropSchedule {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cropName;
    private LocalDate sowingDate;
    private LocalDate fertilizationDate;
    private LocalDate irrigationDate;
    private LocalDate harvestingDate;
    private String notes;

    @ManyToOne
    private Farmer farmer; // link with your Farmer entity
}
