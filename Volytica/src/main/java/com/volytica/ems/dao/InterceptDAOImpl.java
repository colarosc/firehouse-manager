package com.volytica.ems.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.EMSGetIntercepts;

@Repository
public class InterceptDAOImpl implements InterceptDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<EMSGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetIntercepts> query = currentSession.createNativeQuery("EXEC usp_EMS_GetIntercepts :InterceptID, :PCRID, :EMSIncidentNumber, :ExternalSourceID, :StartDate, :EndDate, :FirstName, :LastName", EMSGetIntercepts.class);
		query.setParameter("InterceptID", interceptId);
		query.setParameter("PCRID", pcrId);
		query.setParameter("EMSIncidentNumber", emsIncidentNumber);
		query.setParameter("ExternalSourceID", externalSourceId);
		query.setParameter("StartDate", startDate);
		query.setParameter("EndDate", endDate);
		query.setParameter("FirstName", firstName);
		query.setParameter("LastName", lastName);
		
		List<EMSGetIntercepts> interceptList = query.getResultList();
		
		return interceptList;
	}

}
