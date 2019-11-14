package com.volytica.ems.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.EMSGetPCRStatusList;
import com.volytica.model.storedprocedure.EMSGetPCRs;

@Repository
public class PCRDAOImpl implements PCRDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	
	@Override
	public List<EMSGetPCRs> getPCRs(Integer pcrId, String externalSourceId, String emsIncidentNumber, String startDate, String endDate, String firstName, String lastName) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetPCRs> query = currentSession.createNativeQuery("EXEC usp_EMS_GetPCRs :PCRID, :ExternalSourceID, :IncidentNumber, :StartDate, :EndDate, :FirstName, :LastName", EMSGetPCRs.class);
		query.setParameter("PCRID", pcrId);
		query.setParameter("ExternalSourceID", externalSourceId);
		query.setParameter("IncidentNumber", emsIncidentNumber);
		query.setParameter("StartDate", startDate);
		query.setParameter("EndDate", endDate);
		query.setParameter("FirstName", firstName);
		query.setParameter("LastName", lastName);
		
		List<EMSGetPCRs> pcrList = query.getResultList();
		
		return pcrList;
	}
	
	@Override
	public List<EMSGetPCRStatusList> getPCRStatusList(String status) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetPCRStatusList> query = currentSession.createNativeQuery("EXEC usp_EMS_GetPCRStatusList :Status", EMSGetPCRStatusList.class);
		query.setParameter("Status", status);
		
		List<EMSGetPCRStatusList> pcrStatusList = query.getResultList();
		
		return pcrStatusList;
	}
}
