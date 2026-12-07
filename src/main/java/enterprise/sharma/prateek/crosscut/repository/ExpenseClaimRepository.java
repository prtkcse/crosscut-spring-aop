package enterprise.sharma.prateek.crosscut.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import enterprise.sharma.prateek.crosscut.entity.ExpenseClaim;

public interface ExpenseClaimRepository extends JpaRepository<ExpenseClaim, Long>{

}
