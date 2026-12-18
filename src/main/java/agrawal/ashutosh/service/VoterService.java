package agrawal.ashutosh.service;

import java.util.List;

import org.springframework.stereotype.Service;

import agrawal.ashutosh.Exception.DuplicateResourceException;
import agrawal.ashutosh.Exception.ResourceNotFoundException;
import agrawal.ashutosh.entity.Candidate;
import agrawal.ashutosh.entity.Vote;
import agrawal.ashutosh.entity.Voter;
import agrawal.ashutosh.repository.CandidateRepository;
import agrawal.ashutosh.repository.VoterRepository;
import jakarta.transaction.Transactional;

@Service
public class VoterService {
	
	private VoterRepository voterRepo;
	private CandidateRepository candidateRepo;
	
	public VoterService(VoterRepository voterRepo, CandidateRepository candidateRepo) {
		this.voterRepo = voterRepo;
		this.candidateRepo = candidateRepo;
	}
	
	public Voter addVoter(Voter voter) {
		if(voterRepo.existsByEmail(voter.getEmail())) {
			throw new DuplicateResourceException("email with "+voter.getEmail()+" already exists");
		}
		return voterRepo.save(voter);
	}
	
	public List<Voter> getAllVoters(){
		return voterRepo.findAll();
	}
	
	public Voter findById(Long id) {
		Voter voter=voterRepo.findById(id).orElse(null);
		if(voter==null) {
			throw new ResourceNotFoundException("id with "+ id+" not found");
		}
		return voter;
	}
	
	public Voter updateVoter(long id,Voter updateVoter) {
		Voter voter=voterRepo.findById(id).orElse(null);
		if(voter==null) {
			throw new ResourceNotFoundException("id with "+ id+" not found");
		}
		if(updateVoter.getName()!=null) {
		voter.setName(updateVoter.getName());
		}
		if(updateVoter.getEmail()!=null) {
		voter.setEmail(updateVoter.getEmail());
		}
		voterRepo.save(voter);
		return voter;
	}
	
	@Transactional
	public void deleteVoter(long id) {
		Voter voter=voterRepo.findById(id).orElse(null);
		if(voter==null) {
			throw new ResourceNotFoundException("id with "+ id+" not found. So it cannot be deleted..");
		}
		Vote vote=voter.getVote();
		if(vote!=null) {
			Candidate candidate=vote.getCandidate();
			candidate.setVoteCount(candidate.getVoteCount()-1);
			candidateRepo.save(candidate);
		}
		voterRepo.delete(voter);
	}
	
	

}
