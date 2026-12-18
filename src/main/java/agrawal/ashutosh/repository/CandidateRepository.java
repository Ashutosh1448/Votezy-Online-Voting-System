package agrawal.ashutosh.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import agrawal.ashutosh.entity.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
	
	List<Candidate> findAllByOrderByVoteCountDesc();

}
