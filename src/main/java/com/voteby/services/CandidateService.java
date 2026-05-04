package com.voteby.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voteby.entities.Candidate;
import com.voteby.entities.Vote;
import com.voteby.exceptions.ResourceNotFoundException;
import com.voteby.repositories.CandidateRepository;

@Service
public class CandidateService {

	@Autowired
	private CandidateRepository candidateRepository;
	
	public Candidate addCandidate(Candidate candidate) {		
		return candidateRepository.save(candidate);
	}
	public List<Candidate> getAllCandidate(){
		return candidateRepository.findAll();
	}
	public Candidate getCandidateById(Long id) {
		Candidate candidate = candidateRepository.findById(id).orElse(null);
		if(candidate == null) {
			throw new ResourceNotFoundException("Candidate with id:"+id+" not found");
		}
		return candidate;
	}
	public Candidate updateCandidate(Long id, Candidate updatedCandidate) {
		Candidate candidate = getCandidateById(id);
		if(updatedCandidate.getName()!=null) candidate.setName(updatedCandidate.getName());
		if(updatedCandidate.getParty()!=null) candidate.setParty(updatedCandidate.getParty());
		return candidateRepository.save(candidate);
	}
	
	public void deleteCandidate(Long id) {
		Candidate candidate = getCandidateById(id);
		List<Vote> votes = candidate.getVote();
		for(Vote v : votes) {
			v.setCandidate(null);
		}
		candidate.getVote().clear();
		candidateRepository.delete(candidate);
	}
	
}
