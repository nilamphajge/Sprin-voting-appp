package com.example.demo.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.DAO.Candidate;
import com.example.demo.entity.CandidateDAO;
import com.example.demo.entity.Student;
import com.example.demo.entity.StudentImpl;



@Controller
public class VoltingController {

	@Autowired
	private StudentImpl studentImpl;
	
	@Autowired
	private CandidateDAO candidateDAO;
	
	@GetMapping("/")
	public String showVolte(Model model)
	{
		model.addAttribute("studentObje", new Student());
		
		return "votting";
	}
	
	
	@PostMapping("/showHomePage")
	public String showHomePage(@RequestParam("studentName") String studentName,Model model)
	{
		System.out.println(studentName);
		
		Student byStudentByStudentName = studentImpl.findByStudentByStudentName(studentName);
		
		System.out.println(byStudentByStudentName);
		if(byStudentByStudentName.isHasVote())
		{
			return "already-voted";
		}
		List<Candidate> allCandidate = candidateDAO.loadAllCandidate();
		model.addAttribute("allCandidateData", allCandidate);
		
		return "take-vote";
	}
	
	
	@GetMapping("/submitVote/{id}")
	public String submitVote(@PathVariable("id") int candidateId,   Model model)
	{
		System.out.println(" candidate id capture :"+candidateId);
		
		Candidate byCandidateId = candidateDAO.getCandidateId(candidateId);
		
		System.out.println("andidate id capture by database :"+ byCandidateId);
		
		int updatedVoteCount = (byCandidateId.getVoterCount()+1);
		byCandidateId.setVoterCount(updatedVoteCount);
		
		System.out.println("andidate id capture by database :"+ byCandidateId);
		
		candidateDAO.updateCandidate(byCandidateId);
		
		return "thank-you";
	}
}
