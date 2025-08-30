package org.agrilink.Entity;

//import java.time.LocalDateTime;
//import java.util.List;

//import org.agrilink.Entity.Farmer.FarmerStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

//@Entity
@Table(name = "loan_request")
@Data
@AllArgsConstructor
public class LoanRequest {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@NonNull
	private double amount;
	
	@NonNull
	private double interestRate;
	
	@NonNull
	private int years;
}
