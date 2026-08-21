package com.example.demo.entity;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.DAO.StudentDAO;

@Repository
public class StudentImpl implements StudentDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public Student findByStudentByStudentName(String studentName) {
		
		Session openSession = sessionFactory.openSession();
		
		Query<Student> query = openSession.createQuery("From Student where studentName =:name", Student.class);
		query.setParameter("name", studentName);
		List<Student> resultList = query.getResultList();
		
		Student student = resultList.get(0);
		
		return student;
	}

}
