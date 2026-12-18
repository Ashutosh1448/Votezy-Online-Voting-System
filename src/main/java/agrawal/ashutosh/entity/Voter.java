package agrawal.ashutosh.entity;



import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Entity
@Data
public class Voter {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@NotBlank(message = "name is required..")
	private String name;
	
	@Email(message = "email is required..")
	private String email;
	
	private boolean hasvote=false;
	@JsonIgnore
	@OneToOne(mappedBy = "voter",cascade = CascadeType.ALL)
	private Vote vote;

}
