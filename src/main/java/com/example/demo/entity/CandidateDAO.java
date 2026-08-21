package com.example.demo.entity;

import java.util.List;

import com.example.demo.DAO.Candidate;

public interface CandidateDAO {

	
	public List<Candidate>loadAllCandidate();
	
	public Candidate getCandidateId(int candidateId);
	
	public void  updateCandidate( Candidate candidateId);
}
