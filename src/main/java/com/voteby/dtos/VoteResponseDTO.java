package com.voteby.dtos;

public class VoteResponseDTO {
	private String message;
	private Boolean success;
	private Long voterId;
	private Long candidateId;
	
	
	public VoteResponseDTO() {
		super();
	}
	public VoteResponseDTO(String message, Boolean success, Long voterId, Long candidateId) {
		super();
		this.message = message;
		this.success = success;
		this.voterId = voterId;
		this.candidateId = candidateId;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Boolean getSuccess() {
		return success;
	}
	public void setSuccess(Boolean success) {
		this.success = success;
	}
	public Long getVoterId() {
		return voterId;
	}
	public void setVoterId(Long voterId) {
		this.voterId = voterId;
	}
	public Long getCandidateId() {
		return candidateId;
	}
	public void setCandidateId(Long candidateId) {
		this.candidateId = candidateId;
	}
	
	
}
