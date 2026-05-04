package com.voteby.services;

import java.util.List;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voteby.entities.Candidate;
import com.voteby.entities.Vote;
import com.voteby.entities.Voter;
import com.voteby.exceptions.DuplicateResourceException;
import com.voteby.exceptions.ResourceNotFoundException;
import com.voteby.repositories.CandidateRepository;
import com.voteby.repositories.VoterRepository;

import jakarta.transaction.Transactional;

@Service
public class VoterService {
	private VoterRepository voterRepository;
	private CandidateRepository candidateRepository;
	
//	@Autowired
	public VoterService(VoterRepository voterRepository, CandidateRepository candidateRepository) {
		this.voterRepository = voterRepository;
		this.candidateRepository = candidateRepository;
	}
	
	public Voter registerVoter(Voter voter) {
		if(voterRepository.existsByEmail(voter.getEmail())) {
			throw new DuplicateResourceException("Voter with email id:" + voter.getEmail()); 
		}
		return voterRepository.save(voter);
	}
	
	public List<Voter> getAllVoters(){
		return voterRepository.findAll();
	}
	public Voter getVoterById(Long id) {
		Voter voter = voterRepository.findById(id).orElse(null);
		if(voter == null) {
			throw new ResourceNotFoundException("Voter with id:" + id + " not found");
		}
		
		return voter;
	}
	public Voter updateVoter(Long id, Voter updateVoter) {
		Voter voter = voterRepository.findById(id).orElse(null);
		if(voter == null) {
			throw new ResourceNotFoundException("Voter with id:" + id + " not found");
		}
//		Voter voter = getVoterById(id);
		if(updateVoter.getName()!= null) voter.setName(updateVoter.getName());
		if(updateVoter.getEmail()!= null)voter.setEmail(updateVoter.getEmail());
		return voterRepository.save(voter);
	}
	
	@Transactional
	public void deleteVoter(Long id) {
		Voter voter = voterRepository.findById(id).orElse(null);
		if(voter == null) {
			throw new ResourceNotFoundException("Cannot delete voter with id:" + id + " as it does not exist");
		}
//		Voter voter = getVoterById(id);
		Vote vote = voter.getVote();
		if(vote!= null) {
			Candidate candidate = vote.getCandidate();
			candidate.setVoteCount(candidate.getVoteCount()-1);
			candidateRepository.save(candidate);
		}
		voterRepository.delete(voter);
	}
}
