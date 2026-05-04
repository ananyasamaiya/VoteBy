package com.voteby.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voteby.entities.Candidate;
import com.voteby.entities.Vote;
import com.voteby.entities.Voter;
import com.voteby.exceptions.ResourceNotFoundException;
import com.voteby.exceptions.VoteNotAllowedException;
import com.voteby.repositories.CandidateRepository;
import com.voteby.repositories.VoteRepository;
import com.voteby.repositories.VoterRepository;

import jakarta.transaction.Transactional;

@Service
public class VotingService {
	@Autowired
	private VoteRepository voteRepo;
	@Autowired
	private CandidateRepository candidateRepo;
	@Autowired
	private VoterRepository voterRepo;
	
	@Transactional
	public Vote castVote(Long voterId, Long candidateId){
		if(!voterRepo.existsById(voterId)) {
			throw new ResourceNotFoundException("Voter not found with ID:" + voterId); 
		}
		if(!candidateRepo.existsById(candidateId)) {
			throw new ResourceNotFoundException("Candidate not found with ID:" + candidateId); 
		}
		Voter voter = voterRepo.findById(voterId).get();
		if(voter.isHasVoted()) {
			throw new VoteNotAllowedException("Voter ID:" + voterId + " has already casted vote");
		}
		Candidate candidate = candidateRepo.findById(candidateId).get();
		Vote vote = new Vote();
		vote.setVoter(voter);
		vote.setCandidate(candidate);
//		voteRepo.save(vote);
		
		candidate.setVoteCount(candidate.getVoteCount()+1);
		candidateRepo.save(candidate);
		
		voter.setHasVoted(true);
		voter.setVote(vote);
		voterRepo.save(voter);
		return vote;
	}
	public List<Vote> getAllVotes(){
		return voteRepo.findAll();
	}
}
