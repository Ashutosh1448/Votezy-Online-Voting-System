package agrawal.ashutosh.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class ElectionResultRequestDTO {
	@NotBlank(message = "election name is must..")
	public String electionName;

}
