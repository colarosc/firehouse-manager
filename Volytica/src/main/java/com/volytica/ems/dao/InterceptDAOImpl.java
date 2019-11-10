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
	public List<EMSGetIntercepts> getIntercepts(Integer interceptId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetIntercepts> query = currentSession.createNativeQuery("EXEC usp_EMS_GetIntercepts :InterceptID", EMSGetIntercepts.class);
		query.setParameter("InterceptID", interceptId);
		
		List<EMSGetIntercepts> interceptList = query.getResultList();
		
		return interceptList;
	}

}
