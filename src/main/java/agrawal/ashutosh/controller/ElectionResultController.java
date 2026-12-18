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

import agrawal.ashutosh.dto.ElectionResultRequestDTO;
import agrawal.ashutosh.dto.ElectionResultResponseDTO;
import agrawal.ashutosh.entity.ElectionResult;
import agrawal.ashutosh.service.ElectionResultService;
import jakarta.validation.Valid;

@RestController
@CrossOrigin
@RequestMapping("/api/results")
public class ElectionResultController {
	
	private ElectionResultService service;

	public ElectionResultController(ElectionResultService service) {
		this.service = service;
	}
	@PostMapping("/declare")
	public ResponseEntity<ElectionResultResponseDTO> result(@RequestBody @Valid ElectionResultRequestDTO requestDTO){
		ElectionResult result=service.getResult(requestDTO.getElectionName());
		ElectionResultResponseDTO responseDTO=new ElectionResultResponseDTO();
		responseDTO.setElectionName(result.getElectionName());
		responseDTO.setTotalvotes(result.getTotalVotes());
		responseDTO.setWinnerId(result.getWinner().getId());
		responseDTO.setWinnervote(result.getWinner().getVoteCount());
		return new ResponseEntity<ElectionResultResponseDTO>(responseDTO,HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<ElectionResult>> getallresult(){
		List<ElectionResult> myList=service.getAll();
		return new ResponseEntity<List<ElectionResult>>(myList,HttpStatus.OK);
	}
}
