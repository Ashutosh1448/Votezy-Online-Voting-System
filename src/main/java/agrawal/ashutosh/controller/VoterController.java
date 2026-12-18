package agrawal.ashutosh.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import agrawal.ashutosh.entity.Voter;
import agrawal.ashutosh.service.VoterService;
import ch.qos.logback.classic.model.processor.LogbackClassicDefaultNestedComponentRules;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/voters")
@CrossOrigin
public class VoterController {
	
	private VoterService voterService;

	public VoterController(VoterService voterService) {
		this.voterService = voterService;
	}
	@PostMapping("/register")
	public ResponseEntity<Voter> registerVoter(@RequestBody @Valid Voter voter) {
		Voter ans=voterService.addVoter(voter);
		return new ResponseEntity<>(ans,HttpStatus.CREATED);
	}
	
	@GetMapping("/findVoter/{id}")
	public ResponseEntity<Voter> findById(@PathVariable Long id) {
		Voter voter=voterService.findById(id);
		return new ResponseEntity<>(voter,HttpStatus.OK);
	}
	
	@GetMapping("/findAllVoter")
	public ResponseEntity<List<Voter>> findAll() {
		List<Voter> voterlist=voterService.getAllVoters();
		return new ResponseEntity<>(voterlist,HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Voter> updateVoter(@PathVariable Long id,@RequestBody Voter updatedVoter){
		Voter voter=voterService.updateVoter(id, updatedVoter);
		return new ResponseEntity<>(voter,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable long id){
		voterService.deleteVoter(id);
		return new ResponseEntity<>("voter deleted",HttpStatus.OK);
	}

}
