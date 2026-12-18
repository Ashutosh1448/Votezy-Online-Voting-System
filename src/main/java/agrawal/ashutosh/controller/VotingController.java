package agrawal.ashutosh.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import agrawal.ashutosh.dto.VoteRequestDTO;
import agrawal.ashutosh.dto.VoteresponseDTO;
import agrawal.ashutosh.entity.Vote;
import agrawal.ashutosh.service.VoteService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/votes")
@CrossOrigin
public class VotingController {
	private VoteService voteservice;

	public VotingController(VoteService voteservice) {
		this.voteservice = voteservice;
	}
	
	@PostMapping("/casteVote")
	public ResponseEntity<VoteresponseDTO> casteVote(@RequestBody@Valid VoteRequestDTO DTO){
		Vote vote=voteservice.CasteVote(DTO.getCandidateid(),DTO.getVoterid());
		VoteresponseDTO response=new VoteresponseDTO();
		response.setMessage("Vote Casted Successfully..");
		response.setSuccess(true);
		response.setCandidateID(vote.getCandidateID());
		response.setVoterID(vote.getVoterID());
		return new ResponseEntity<VoteresponseDTO>(response,HttpStatus.CREATED);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Vote>> getAll(){
		List<Vote> getallList=voteservice.getAllVotes();
		return new ResponseEntity<List<Vote>>(getallList,HttpStatus.OK);
		
	}
	

}
