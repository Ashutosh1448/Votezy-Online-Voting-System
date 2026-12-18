package agrawal.ashutosh.service;

import java.security.KeyStore.PrivateKeyEntry;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import agrawal.ashutosh.Exception.ResourceNotFoundException;
import agrawal.ashutosh.entity.Candidate;
import agrawal.ashutosh.entity.ElectionResult;
import agrawal.ashutosh.repository.CandidateRepository;
import agrawal.ashutosh.repository.ElectionResultRepository;
import agrawal.ashutosh.repository.VoteRepository;

@Service
public class ElectionResultService {
	
	private ElectionResultRepository electionResultRepository;
	private CandidateRepository candidateRepository;
	private VoteRepository voteRepository;

	
	
	public ElectionResultService(ElectionResultRepository electionResultRepository, CandidateRepository candidateRepository, VoteRepository voteRepository) {
		this.electionResultRepository = electionResultRepository;
		this.candidateRepository = candidateRepository;
		this.voteRepository = voteRepository;
	}
	
	public ElectionResult getResult(String electionname) {
		Optional<ElectionResult> existingresult=electionResultRepository.findAByElectionName(electionname);
		if(existingresult.isPresent()) {
			return existingresult.get();			
		}
		if(voteRepository.count()==0) {
			throw new IllegalStateException("cannot declare result as no voting is done");
		}
		List<Candidate>candidates=candidateRepository.findAllByOrderByVoteCountDesc();
		if(candidates.isEmpty()) {
			throw new ResourceNotFoundException("candidate not found");
		}
		
		ElectionResult result=new ElectionResult();
		result.setElectionName(electionname);;
		
		int totalvote=0;
		
		for(Candidate c:candidates) {
			totalvote+=c.getVoteCount();
		}
		result.setTotalVotes(totalvote);
		result.setWinner(candidates.get(0));
		return electionResultRepository.save(result);
	}
	
	public List<ElectionResult> getAll(){
		return electionResultRepository.findAll();
	}
}
