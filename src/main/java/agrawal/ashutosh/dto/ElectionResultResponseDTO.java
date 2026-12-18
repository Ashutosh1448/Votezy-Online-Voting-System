package agrawal.ashutosh.dto;

import java.util.function.LongToDoubleFunction;

import lombok.AllArgsConstructor;
import lombok.Data;
@Data

public class ElectionResultResponseDTO {
	
	public String ElectionName;
	public long winnerId;
	public int totalvotes;
	public int winnervote;

}
