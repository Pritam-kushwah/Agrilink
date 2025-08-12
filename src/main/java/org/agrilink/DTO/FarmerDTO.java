package org.agrilink.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class FarmerDTO {
    private Long id;
    
    @NotBlank(message = "Name is required")
    private String name;
    
    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    private String phone;
    
    @NotBlank(message = "Location is required")
    private String location;
    
    @Email(message = "Invalid email format")
    private String email;
    
    //private String password;
    
    @NotNull(message = "Farme size is required")
    private double farmSize;
    
    @NotNull(message = "Experiece is required")
    private double experience;
    
   // @NotBlank(message = " is required")
    private String cropType;
}
