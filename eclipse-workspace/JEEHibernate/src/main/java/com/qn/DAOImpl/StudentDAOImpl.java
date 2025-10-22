package com.qn.DAOImpl;

import org.hibernate.cfg.Configuration;
import com.qn.entity.*;

import com.mysql.cj.Session;
import com.qn.DAO.StudentDAO;
import com.qn.entity.Student;


public class StudentDAOImpl implements StudentDAO {
	org.hibernate.Session session = null;
	
	public StudentDAOImpl() {
		session =  new Configuration()
				.configure().
				addAnnotatedClass(Student.class).
				buildSessionFactory().
				openSession();
	}

	@Override
	public int add(Student s) {
		session.beginTransaction();
		session.persist(s);
		session.getTransaction().commit();
		return 1;
				
	}

	
}
