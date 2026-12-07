package enterprise.sharma.prateek.crosscut.dto;

import java.time.LocalDateTime;

public record ApiError(

		LocalDateTime timestamp, int status, String error, String message

) {

}
