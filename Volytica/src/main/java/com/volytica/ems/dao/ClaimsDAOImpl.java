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
	public List<EMSGetClaims> getClaims(String pcrId, String incidentNumber, String billingCompanyId, String startDate, String endDate) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetClaims> query = currentSession.createNativeQuery("EXEC usp_EMS_GetClaims :PCRID, :IncidentNumber, :BillingCompanyID, :StartDate, :EndDate", EMSGetClaims.class);
		query.setParameter("PCRID", pcrId);
		query.setParameter("IncidentNumber", incidentNumber);
		query.setParameter("BillingCompanyID", billingCompanyId);
		query.setParameter("StartDate", startDate);
		query.setParameter("EndDate", endDate);
		
		List<EMSGetClaims> claimsList = query.getResultList();
		
		return claimsList;
	}
}