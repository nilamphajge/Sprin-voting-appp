package com.example.demo.entity;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.DAO.Candidate;

@Repository
public class CandidateImpl implements CandidateDAO {

	
	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<Candidate> loadAllCandidate() {
		
		Session session =sessionFactory.openSession();
		Query<Candidate> query = session.createQuery("From Candidate", Candidate.class);
		
		List<Candidate> resultList = query.getResultList();
		return resultList;
	}

	@Override
	public Candidate getCandidateId(int candidateId) {
		Session session =sessionFactory.openSession();
		Candidate getCandidateId = session.get(Candidate.class, candidateId);
		return getCandidateId;
	}

	@Override
	public void updateCandidate(Candidate candidateId) {
		// TODO Auto-generated method stub
		Session session =sessionFactory.openSession();
		session.beginTransaction();
		session.saveOrUpdate(candidateId);
		session.getTransaction().commit();
		session.close();
	}

}
