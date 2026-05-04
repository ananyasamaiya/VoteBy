package com.voteby.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voteby.entities.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Long>{

	List<Candidate> findAllByOrderByVoteCountDesc();
	
}
