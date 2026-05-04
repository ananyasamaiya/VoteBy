package com.voteby.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voteby.entities.Vote;

public interface VoteRepository extends JpaRepository<Vote, Long>{

}
