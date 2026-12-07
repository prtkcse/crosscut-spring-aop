package enterprise.sharma.prateek.crosscut.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateClaimRequest(

		@NotBlank(message = "Employee ID is required") 
		String employeeId,

		@NotNull(message = "Claim amount is required") @DecimalMin(value = "0.01", message = "Claim amount must be greater than zero") 
		BigDecimal amount,

		@NotBlank(message = "Description is required") @Size(max = 500, message = "Description cannot exceed 500 characters") 
		String description

) {

}
