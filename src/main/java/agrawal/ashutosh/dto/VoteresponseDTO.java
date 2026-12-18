package agrawal.ashutosh.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VoteresponseDTO {
	private String message;
	private boolean success;
	private Long voterID;
	private Long candidateID;

}
