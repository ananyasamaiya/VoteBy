package com.voteby.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voteby.entities.Voter;

public interface VoterRepository extends JpaRepository<Voter, Long>{

	boolean existsByEmail(String email);
}
