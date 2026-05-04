package com.voteby.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voteby.entities.Candidate;
import com.voteby.entities.ElectionResult;
import com.voteby.exceptions.ResourceNotFoundException;
import com.voteby.repositories.CandidateRepository;
import com.voteby.repositories.ElectionResultRepository;
import com.voteby.repositories.VoteRepository;

@Service
public class ElectionResultService {

	@Autowired
	private ElectionResultRepository electionResultRepo;
	
	@Autowired
	private CandidateRepository candidateRepo;
	
	@Autowired
	private VoteRepository voteRepo;
	
	public ElectionResult declareElectionResult(String electionName) {
		Optional<ElectionResult> existingResult = electionResultRepo.findByElectionName(electionName);
		if(existingResult.isPresent()) {
			return existingResult.get();
		}
		if(voteRepo.count() == 0) {
			throw new IllegalStateException("Cannot declare the result as no votes have been casted");
		}
		
		List<Candidate> allCandidates = candidateRepo.findAllByOrderByVoteCountDesc();
		if(allCandidates.isEmpty()) {
			throw new ResourceNotFoundException("No candidates avaiable");
		}
		Candidate winner = allCandidates.get(0);
		int totalVotes = 0;
		for(Candidate candidate : allCandidates) {
			totalVotes+=candidate.getVoteCount();
		}
		
		ElectionResult result = new ElectionResult();
		result.setElectionName(electionName);
		result.setWinner(winner);
		result.setTotalVotes(totalVotes);
		
		return electionResultRepo.save(result);
	}
	public List<ElectionResult> getAllResults(){
		return electionResultRepo.findAll();
	}
} 
