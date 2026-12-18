package agrawal.ashutosh.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import agrawal.ashutosh.entity.Voter;

public interface VoterRepository extends JpaRepository<Voter, Long> {
	
	boolean existsByEmail(String email);

}
