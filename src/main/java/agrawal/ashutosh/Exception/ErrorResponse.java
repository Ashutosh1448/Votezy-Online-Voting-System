package agrawal.ashutosh.Exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@Data
@NoArgsConstructor
public class ErrorResponse {
	
	private int statuscode;
	private String message;

}
