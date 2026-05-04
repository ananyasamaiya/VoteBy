package com.voteby.dtos;

import jakarta.validation.constraints.NotBlank;

public class ElectionResultRequestDTO {

	@NotBlank(message = "Election name required")
	private String electionName;

	
	public ElectionResultRequestDTO() {
		super();
	}

	public ElectionResultRequestDTO(@NotBlank(message = "Election name required") String electionName) {
		super();
		this.electionName = electionName;
	}

	public String getElectionName() {
		return electionName;
	}

	public void setElectionName(String electionName) {
		this.electionName = electionName;
	}
	
}
