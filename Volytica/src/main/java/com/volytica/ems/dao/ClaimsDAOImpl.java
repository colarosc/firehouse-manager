package com.volytica.ems.dao;

import java.util.List;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.model.storedprocedure.EMSGetClaims;

@Repository
public class ClaimsDAOImpl implements ClaimsDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public List<EMSGetClaims> getClaims(String PCRID, String BillingCompanyId) {
		// TODO Auto-generated method stub
		return null;
	}
}
