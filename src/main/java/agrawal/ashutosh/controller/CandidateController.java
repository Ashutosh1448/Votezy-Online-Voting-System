package agrawal.ashutosh.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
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

import agrawal.ashutosh.entity.Candidate;
import agrawal.ashutosh.service.CandidateService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/candidates")
@CrossOrigin


public class CandidateController {
	
	private CandidateService service;

	public CandidateController(CandidateService service) {
		this.service = service;
	}
	@PostMapping("/add")
	public ResponseEntity<Candidate> addCandidate(@Valid @RequestBody Candidate candidate){
		Candidate cand=service.addcandidate(candidate);
		return new ResponseEntity<>(cand,HttpStatus.CREATED);
	}
	@GetMapping("/getAll")
	public ResponseEntity<List<Candidate>> getAllCandidates(){
		List<Candidate> candlistList=service.getAllCandidates();
		return new ResponseEntity<>(candlistList,HttpStatus.OK);
	}
	@GetMapping("/findCandidate/{id}")
	public ResponseEntity<Candidate> getCandidate(@PathVariable long id){
		Candidate candidate=service.getCandidate(id);
		return new ResponseEntity<>(candidate,HttpStatus.OK);
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<Candidate> update(@PathVariable long id,@RequestBody Candidate updateCandidate){
		Candidate candidate=service.update(id, updateCandidate);
		return new ResponseEntity<Candidate>(candidate,HttpStatus.OK);
}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable long id){
		service.deleteCandidate(id);
		return new ResponseEntity<String>("Candidate deleted",HttpStatus.OK);
	}
	
}
