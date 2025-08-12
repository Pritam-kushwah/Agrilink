package org.agrilink.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "market_demands")
public class MarketDemand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer_id", nullable = false)
    private Buyer buyer;

    @NotBlank(message = "Crop type is required")
    private String cropType;

    @NotNull(message = "Quantity required is required")
    private Double quantityRequired;

    @NotBlank(message = "Unit is required")
    private String unit;

    private Double offeredPrice;

    @Enumerated(EnumType.STRING)
    private Produce.QualityGrade requiredGrade;

    private LocalDate requiredBy;

    @Enumerated(EnumType.STRING)
    private DemandStatus status = DemandStatus.OPEN;

    private String description;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    
    public enum DemandStatus {
        OPEN, CLOSED, FULFILLED
    }
}
