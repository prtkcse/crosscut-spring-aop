package enterprise.sharma.prateek.crosscut.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import enterprise.sharma.prateek.crosscut.entity.ClaimStatus;
import enterprise.sharma.prateek.crosscut.entity.ExpenseClaim;

public record ExpenseClaimResponse(

		Long id, String employeeId, BigDecimal amount, String description, ClaimStatus status, LocalDateTime createdAt

) {

	public static ExpenseClaimResponse from(ExpenseClaim claim) {

		return new ExpenseClaimResponse(claim.getId(), claim.getEmployeeId(), claim.getAmount(), claim.getDescription(),
				claim.getStatus(), claim.getCreatedAt());
	}

}
