package agrawal.ashutosh.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import agrawal.ashutosh.entity.ElectionResult;


public interface ElectionResultRepository extends JpaRepository<ElectionResult, Long> {
	
	Optional<ElectionResult>  findAByElectionName(String electionName);

}
