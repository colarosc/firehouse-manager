package com.volytica.ems.dao;

import java.util.List;

import javax.naming.spi.DirStateFactory.Result;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.omg.CORBA.PRIVATE_MEMBER;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.InterceptGetIntercepts;
import com.volytica.model.storedprocedure.InterceptGetActivityByDate;
import com.volytica.model.storedprocedure.InterceptGetListByStatus;

@Repository
public class InterceptDAOImpl implements InterceptDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<InterceptGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetIntercepts> query = currentSession.createNativeQuery("EXEC usp_Intercept_GetIntercepts :InterceptID, :PCRID, :EMSIncidentNumber, :ExternalSourceID, :StartDate, :EndDate, :FirstName, :LastName", InterceptGetIntercepts.class);
		query.setParameter("InterceptID", interceptId);
		query.setParameter("PCRID", pcrId);
		query.setParameter("EMSIncidentNumber", emsIncidentNumber);
		query.setParameter("ExternalSourceID", externalSourceId);
		query.setParameter("StartDate", startDate);
		query.setParameter("EndDate", endDate);
		query.setParameter("FirstName", firstName);
		query.setParameter("LastName", lastName);
		
		List<InterceptGetIntercepts> interceptList = query.getResultList();
		
		return interceptList;
	}

	@Override
	public List<InterceptGetListByStatus> getInterceptStatusList(String status) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetListByStatus> query = currentSession.createNativeQuery("EXEC usp_Intercept_GetListByStatus :Status", InterceptGetListByStatus.class);
		query.setParameter("Status", status);
		
		List<InterceptGetListByStatus> interceptList = query.getResultList();
		
		return interceptList;
	}

	@Override
	public List<InterceptGetActivityByDate> getActivityByDate(String interceptDate) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetActivityByDate> query = currentSession.createNativeQuery("EXEC usp_Intercept_GetActivityByDate :IncidentDate", InterceptGetActivityByDate.class);
		query.setParameter("IncidentDate", interceptDate);
		
		List<InterceptGetActivityByDate> activityList = query.getResultList();
		
		return activityList;
	}
	
	@Override
	public void saveIntercept(InterceptGetIntercepts intercept) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetIntercepts> query = currentSession.createNativeQuery("EXEC usp_Intercept_SaveIntercept :InterceptID, :PCRID", InterceptGetIntercepts.class);
		query.setParameter("InterceptID", intercept.getInterceptId());
		query.setParameter("PCRID", intercept.getPcrId());
		query.executeUpdate();
	}
	
	@Override
	public void deleteIntercept(InterceptGetIntercepts intercept) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetIntercepts> query = currentSession.createNativeQuery("EXEC usp_Intercept_DeleteIntercept :InterceptID", InterceptGetIntercepts.class);
		query.setParameter("InterceptID", intercept.getInterceptId());
		query.executeUpdate();
	}
	
	@Override
	public void assignPCRtoIntercept(InterceptGetIntercepts intercept) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetIntercepts> query = currentSession.createNativeQuery("EXEC usp_Intercept_AssignPCRtoIntercept :InterceptID, :PCRID", InterceptGetIntercepts.class);
		query.setParameter("InterceptID", intercept.getInterceptId());
		query.setParameter("PCRID", intercept.getPcrId());
		query.executeUpdate();
	}

	@Override
	public void unassignPCRFromIntercept(InterceptGetIntercepts intercept) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query query = currentSession.createNativeQuery("EXEC usp_Intercept_UnassignPCRFromIntercept :InterceptID");
		query.setParameter("InterceptID", intercept.getInterceptId());
		query.executeUpdate();
	}

	@Override
	public void processInterceptPayment() {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query query = currentSession.createNativeQuery("EXEC usp_Intercept_ProcessApproved");
		query.executeUpdate();
	}
	
	@Override
	public void approvePaymentOverride(int interceptId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query query = currentSession.createNativeQuery("EXEC usp_Intercept_SetPaymentOverride :InterceptID");
		query.setParameter("InterceptID", interceptId);
		query.executeUpdate();
	}
}
