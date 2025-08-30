package org.agrilink.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

//@Entity
@Table(name="loan_response")
@Data
@AllArgsConstructor
public class LoanResponse {

//	@Id
//	@GeneratedValue(strategy=GenerationType.IDENTITY)
//	private int id;
	
	private double emi;
	
	private double totalPayment;
	
	private double totalInteres;
}
