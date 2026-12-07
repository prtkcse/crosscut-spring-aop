package enterprise.sharma.prateek.crosscut.exception;

public class ClaimNotFoundException extends RuntimeException{

	public ClaimNotFoundException(Long id) {
		super("Expense claim not found with ID: " + id);
	}

}
