package agrawal.ashutosh.service;

import java.util.List;

import org.springframework.stereotype.Service;

import agrawal.ashutosh.Exception.ResourceNotFoundException;
import agrawal.ashutosh.Exception.VoteNotAllowedResponse;
import agrawal.ashutosh.entity.Candidate;
import agrawal.ashutosh.entity.Vote;
import agrawal.ashutosh.entity.Voter;
import agrawal.ashutosh.repository.CandidateRepository;
import agrawal.ashutosh.repository.VoteRepository;
import agrawal.ashutosh.repository.VoterRepository;
import jakarta.transaction.Transactional;
@Service
public class VoteService {
	
	private VoterRepository voterRepository;
	private VoteRepository voteRepository;
	private CandidateRepository candidateRepository;
	public VoteService(VoterRepository voterRepository, VoteRepository voteRepository,CandidateRepository candidateRepository) {
		this.voterRepository = voterRepository;
		this.voteRepository = voteRepository;
		this.candidateRepository = candidateRepository;
	}
	
	@Transactional
	public Vote CasteVote(long CandidateId,long VoterId) {
		Voter voter=voterRepository.findById(VoterId).orElse(null);
		if(voter==null) {
			throw new ResourceNotFoundException("voter id with "+VoterId+" not found" );
		}
		Candidate candidate=candidateRepository.findById(CandidateId).orElse(null);
		if(candidate==null) {
			throw new ResourceNotFoundException("candidate id with "+CandidateId+" not found" );
		}
		if(voter.isHasvote()) {
			throw new VoteNotAllowedResponse("voter with "+VoterId+" has already voted..");
		}
		Vote vote=new Vote();
		vote.setVoter(voter);
		vote.setCandidate(candidate);
		voteRepository.save(vote);
		
		candidate.setVoteCount(candidate.getVoteCount()+1);
		candidateRepository.save(candidate);
		
		voter.setHasvote(true);
		voterRepository.save(voter);
		
		
		return vote;
	}
	public List<Vote> getAllVotes(){
		return voteRepository.findAll();
	}
	
	
	}
	
	
	
	


