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

import com.voteby.dtos.ElectionResultRequestDTO;
import com.voteby.dtos.ElectionResultResponseDTO;
import com.voteby.entities.ElectionResult;
import com.voteby.services.ElectionResultService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/election-result")
public class ElectionResultController {

	@Autowired
	private ElectionResultService electionResultServ;
	
	@PostMapping("/declare")
	public ResponseEntity<ElectionResultResponseDTO> declareElectionResult(@RequestBody @Valid ElectionResultRequestDTO electionResultDTO){
		ElectionResult result = electionResultServ.declareElectionResult(electionResultDTO.getElectionName());
		
		ElectionResultResponseDTO responseDTO = new ElectionResultResponseDTO();
		responseDTO.setElectionName(result.getElectionName());
		responseDTO.setTotalVotes(result.getTotalVotes());
		responseDTO.setWinnerId(result.getWinnerId());
		responseDTO.setWinnerVotes(result.getWinner().getVoteCount());
		
		return new ResponseEntity<>(responseDTO,HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<ElectionResult>> getAllResults(){
		List<ElectionResult> results = electionResultServ.getAllResults();
		return new ResponseEntity<>(results,HttpStatus.OK);
	}
}
