package enterprise.sharma.prateek.crosscut.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import enterprise.sharma.prateek.crosscut.annotation.Loggable;
import enterprise.sharma.prateek.crosscut.annotation.TrackPerformance;
import enterprise.sharma.prateek.crosscut.dto.CreateClaimRequest;
import enterprise.sharma.prateek.crosscut.dto.ExpenseClaimResponse;
import enterprise.sharma.prateek.crosscut.entity.ClaimStatus;
import enterprise.sharma.prateek.crosscut.entity.ExpenseClaim;
import enterprise.sharma.prateek.crosscut.exception.ClaimAlreadyApprovedException;
import enterprise.sharma.prateek.crosscut.exception.ClaimNotFoundException;
import enterprise.sharma.prateek.crosscut.repository.ExpenseClaimRepository;

@Service
public class ExpenseClaimService {

	private final ExpenseClaimRepository repository;

	public ExpenseClaimService(ExpenseClaimRepository repository) {

		this.repository = repository;
	}

	// Submit a new expense claim
	@Loggable
	@TrackPerformance
	@Transactional
	public ExpenseClaimResponse createClaim(CreateClaimRequest request) {

		ExpenseClaim claim = new ExpenseClaim(request.employeeId(), request.amount(), request.description());

		ExpenseClaim savedClaim = repository.save(claim);

		return ExpenseClaimResponse.from(savedClaim);
	}

	// Retrieve an individual expense claim
	@Loggable
	@TrackPerformance
	@Transactional(readOnly = true)
	public ExpenseClaimResponse getClaim(Long id) {

		ExpenseClaim claim = repository.findById(id).orElseThrow(() -> new ClaimNotFoundException(id));

		return ExpenseClaimResponse.from(claim);
	}

	// Retrieve all expense claims
	@Loggable
	@TrackPerformance
	@Transactional(readOnly = true)
	public List<ExpenseClaimResponse> getAllClaims() {

		return repository.findAll().stream().map(ExpenseClaimResponse::from).collect(Collectors.toList());
	}

	// Approve an expense claim
	@Loggable
	@TrackPerformance
	@Transactional
	public ExpenseClaimResponse approveClaim(Long id) {

		ExpenseClaim claim = repository.findById(id).orElseThrow(() -> new ClaimNotFoundException(id));

		if (claim.getStatus() == ClaimStatus.APPROVED) {
			throw new ClaimAlreadyApprovedException(id);
		}

		claim.approve();

		ExpenseClaim savedClaim = repository.save(claim);

		return ExpenseClaimResponse.from(savedClaim);
	}

}
