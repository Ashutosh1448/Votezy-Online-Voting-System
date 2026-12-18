package agrawal.ashutosh.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class ElectionResult {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@NotBlank(message = "election name is required..")
	private String electionName;
	
	private int totalVotes;
	
	@JsonIgnore
	@OneToOne
	@JoinColumn(name = "winner_id")
	private Candidate winner;
	
	@JsonProperty("winnerid")
	public long getcandidateId() {
		return winner!=null?winner.getId():null;
		
	}
}
