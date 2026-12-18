package agrawal.ashutosh.service;

import java.util.List;

import org.springframework.stereotype.Service;

import agrawal.ashutosh.Exception.ResourceNotFoundException;
import agrawal.ashutosh.entity.Candidate;
import agrawal.ashutosh.entity.Vote;
import agrawal.ashutosh.repository.CandidateRepository;
import agrawal.ashutosh.repository.VoteRepository;

@Service
public class CandidateService {
	
	private CandidateRepository candidateRepository;
	

	public CandidateService(CandidateRepository candidateRepository,VoteRepository voteRepository) {
		this.candidateRepository = candidateRepository;
	
	}
	
	public Candidate addcandidate(Candidate c) {
		return candidateRepository.save(c);
	}
	
	public Candidate getCandidate(long id) {
		Candidate candidate=candidateRepository.findById(id).orElse(null);
		if(candidate==null) {
			throw new ResourceNotFoundException("Candidate with id "+id+" not found");
		}
		return candidate;
	}
	
	public List<Candidate> getAllCandidates(){
		return candidateRepository.findAll();
	}
	
	public List<Candidate> findAllByOrderByVoteCountDesc(){
		return candidateRepository.findAllByOrderByVoteCountDesc();
	}
	
	public Candidate update(Long id, Candidate updateCandidate) {
		Candidate candidate=candidateRepository.findById(id).orElse(null);
		if(candidate==null) {
			throw new ResourceNotFoundException("Candidate with id "+id+" not found");
		}
		if(updateCandidate.getName()!=null) {
			candidate.setName(updateCandidate.getName());
		}
		if(updateCandidate.getParty()!=null) {
			candidate.setParty(updateCandidate.getParty());
		}
		return candidateRepository.save(candidate);
	}
	
	public void deleteCandidate(long id) {
		Candidate candidate=candidateRepository.findById(id).orElse(null);
		if(candidate==null) {
			throw new ResourceNotFoundException("Candidate with id "+id+" not found");
		}
		List<Vote> vote=candidate.getVotes();
		for(Vote v:vote) {
			v.setCandidate(null);
		}
		candidate.getVotes().clear();
		candidateRepository.delete(candidate);
	}
}
