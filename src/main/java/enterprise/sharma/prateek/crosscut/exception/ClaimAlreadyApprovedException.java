package enterprise.sharma.prateek.crosscut.exception;

public class ClaimAlreadyApprovedException extends RuntimeException {

	public ClaimAlreadyApprovedException(Long id) {
		super("Expense claim is already approved: " + id);
	}

}
