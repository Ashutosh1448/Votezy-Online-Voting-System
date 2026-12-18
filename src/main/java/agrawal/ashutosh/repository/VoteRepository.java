package agrawal.ashutosh.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import agrawal.ashutosh.entity.Vote;

public interface VoteRepository extends JpaRepository<Vote, Long> {

}
