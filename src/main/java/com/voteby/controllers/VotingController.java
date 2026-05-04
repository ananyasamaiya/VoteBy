package com.voteby.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voteby.dtos.VoteRequestDTO;
import com.voteby.dtos.VoteResponseDTO;
import com.voteby.entities.Vote;
import com.voteby.services.VotingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/votes")
public class VotingController {
	@Autowired
	private VotingService votingService;
	
	@PostMapping("/vote")
	public ResponseEntity<VoteResponseDTO> castVote(@RequestBody @Valid VoteRequestDTO voteReq){
		Vote vote = votingService.castVote(voteReq.getVoterId(), voteReq.getCandidateId());
		VoteResponseDTO voteResp = new VoteResponseDTO("Vote casted successfully", true, vote.getVoterId(), vote.getCandidateId());
		return new ResponseEntity<>(voteResp,HttpStatus.CREATED );
	}
	
	@GetMapping
	public ResponseEntity<List<Vote>> getAllVotes(){
		List<Vote> voteList = votingService.getAllVotes();
		return new ResponseEntity<>(voteList,HttpStatus.OK);
	}
}
