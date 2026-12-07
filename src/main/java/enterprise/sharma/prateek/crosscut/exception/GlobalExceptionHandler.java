package enterprise.sharma.prateek.crosscut.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import enterprise.sharma.prateek.crosscut.dto.ApiError;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ClaimNotFoundException.class)
	public ResponseEntity<ApiError> handleNotFound(ClaimNotFoundException exception) {

		return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage());
	}

	@ExceptionHandler(ClaimAlreadyApprovedException.class)
	public ResponseEntity<ApiError> handleAlreadyApproved(ClaimAlreadyApprovedException exception) {

		return buildResponse(HttpStatus.CONFLICT, exception.getMessage());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException exception) {

		String message = exception.getBindingResult().getFieldErrors().stream()
				.map(error -> error.getField() + ": " + error.getDefaultMessage()).findFirst()
				.orElse("Invalid request");

		return buildResponse(HttpStatus.BAD_REQUEST, message);
	}

	private ResponseEntity<ApiError> buildResponse(HttpStatus status, String message) {

		ApiError error = new ApiError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message);

		return ResponseEntity.status(status).body(error);
	}

}
