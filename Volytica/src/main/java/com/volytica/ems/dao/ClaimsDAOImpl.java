package com.volytica.ems.dao;

import java.util.List;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.EMSGetClaims;

@Repository
public class ClaimsDAOImpl implements ClaimsDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public List<EMSGetClaims> getClaims(Integer emsClaimsId, String externalPcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetClaims> query = currentSession.createNativeQuery("EXEC usp_EMS_GetClaims :EMSClaimsID, :PCRID, :EMSIncidentNumber, :ExternalSourceID, :StartDate, :EndDate, :FirstName, :LastName", EMSGetClaims.class);
		query.setParameter("EMSClaimsID", emsClaimsId);
		query.setParameter("PCRID", externalPcrId);
		query.setParameter("EMSIncidentNumber", emsIncidentNumber);
		query.setParameter("ExternalSourceID", externalSourceId);
		query.setParameter("StartDate", startDate);
		query.setParameter("EndDate", endDate);
		query.setParameter("FirstName", firstName);
		query.setParameter("LastName", lastName);
		
		List<EMSGetClaims> claimsList = query.getResultList();
		
		return claimsList;
	}
}