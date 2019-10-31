package com.volytica.ems.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.EMSGetActivity;
import com.volytica.model.storedprocedure.EMSGetDashboardTotals;

@Repository
public class EMSDAOImpl implements EMSDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public EMSGetDashboardTotals getDashboardTotals() {
		
		return null;
	}

	@Override
	public List<EMSGetActivity> getActivity(int activityId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetActivity> query = currentSession.createNativeQuery("EXEC usp_EMS_GetActivity :ActivityID", EMSGetActivity.class);
		query.setParameter("ActivityID", activityId);
		
		List<EMSGetActivity> activityList = query.getResultList();
		
		return activityList;
	}

}
