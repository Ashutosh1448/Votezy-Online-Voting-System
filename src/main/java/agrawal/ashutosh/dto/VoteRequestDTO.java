package agrawal.ashutosh.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VoteRequestDTO {
	@NotNull(message = "voterid is required")
	private long voterid;
	@NotNull(message = "candidate id is requires")
	private long candidateid;

}
