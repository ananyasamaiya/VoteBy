package com.voteby.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voteby.entities.ElectionResult;

public interface ElectionResultRepository extends JpaRepository<ElectionResult, Long>{
	
	Optional<ElectionResult> findByElectionName(String electionName);
}
  