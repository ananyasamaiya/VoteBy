package com.voteby.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voteby.entities.Voter;
import com.voteby.services.VoterService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/voters")
//@CrossOrigin
public class VoterController {

	private VoterService voterService;
	
	public VoterController(VoterService voterService) {
		this.voterService = voterService;
	}

	@PostMapping("/register")
	public ResponseEntity<Voter> registerVoter(@RequestBody @Valid Voter voter) {
		Voter saveVoter = voterService.registerVoter(voter);
		return new ResponseEntity<>(saveVoter,HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Voter> getVoterById(@PathVariable Long id){
		Voter voter = voterService.getVoterById(id);
		return new ResponseEntity<>(voter,HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<Voter>> getAllVoters(){
		List<Voter> voterList = voterService.getAllVoters();
		return new ResponseEntity<>(voterList,HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Voter> updateVoter(@PathVariable Long id, @RequestBody Voter voter){
		Voter updateVoter = voterService.updateVoter(id, voter);
		
		return new ResponseEntity<>(updateVoter,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteVoter(@PathVariable Long id){
		voterService.deleteVoter(id);
		return new ResponseEntity<>("Voter with id:"+id+" deleted",HttpStatus.OK);
	}
}
