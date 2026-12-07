package enterprise.sharma.prateek.crosscut.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import enterprise.sharma.prateek.crosscut.dto.CreateClaimRequest;
import enterprise.sharma.prateek.crosscut.dto.ExpenseClaimResponse;
import enterprise.sharma.prateek.crosscut.service.ExpenseClaimService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/claims")
public class ExpenseClaimController {

	private final ExpenseClaimService service;

	public ExpenseClaimController(ExpenseClaimService service) {

		this.service = service;
	}

	@PostMapping
	public ResponseEntity<ExpenseClaimResponse> createClaim(@Valid @RequestBody CreateClaimRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(service.createClaim(request));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ExpenseClaimResponse> getClaim(@PathVariable Long id) {

		return ResponseEntity.ok(service.getClaim(id));
	}

	@GetMapping
	public ResponseEntity<List<ExpenseClaimResponse>> getAllClaims() {

		return ResponseEntity.ok(service.getAllClaims());
	}

	@PatchMapping("/{id}/approve")
	public ResponseEntity<ExpenseClaimResponse> approveClaim(@PathVariable Long id) {

		return ResponseEntity.ok(service.approveClaim(id));
	}

}
