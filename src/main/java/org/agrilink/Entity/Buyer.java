package org.agrilink.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "buyers")
@Data
public class Buyer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Company name is required")
    private String companyName;

    @NotBlank(message = "Contact person is required")
    private String contactPerson;

    @NotBlank(message = "Phone is required")
    private String phone;

    @Email(message = "Invalid email format")
    private String email;

    private String location;

    @Enumerated(EnumType.STRING)
    private BuyerType buyerType;

    private String password;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    
    public enum BuyerType {
        WHOLESALER, RETAILER, PROCESSOR, EXPORTER
    }
}
