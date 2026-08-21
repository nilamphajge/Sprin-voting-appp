package com.example.demo.DAO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="lead_candidates")
public class Candidate {

	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name= "candidate_id")
	private int candidateId;
	
	@Column(name= "candidate_name")
	private String candidateName;
	
	@Column(name= "no_of_votes")
	private int voterCount;

	public int getCandidateId() {
		return candidateId;
	}

	public void setCandidateId(int candidateId) {
		this.candidateId = candidateId;
	}

	public String getCandidateName() {
		return candidateName;
	}

	public void setCandidateName(String candidateName) {
		this.candidateName = candidateName;
	}

	public int getVoterCount() {
		return voterCount;
	}

	public void setVoterCount(int voterCount) {
		this.voterCount = voterCount;
	}

	@Override
	public String toString() {
		return "Candidate [candidateId=" + candidateId + ", candidateName=" + candidateName + ", voterCount="
				+ voterCount + "]";
	}
	
	
	
}
