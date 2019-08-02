package com.volytica.ems.dao;

import java.util.List;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class ClaimsDAOImpl implements ClaimsDAO {

	@Autowired
	private SessionFactory sessionFactory;
	/*
	@Override
	@Transactional
	public List<ClaimsTable> getClaims() {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ClaimsTable> theQuery = currentSession.createQuery("from ClaimsTable",ClaimsTable.class);
		
		List<ClaimsTable> claims = theQuery.getResultList();
		
		return claims;
	}*/
	
	@Override
	@Transactional
	public void getClaims() {
		
	}
}
