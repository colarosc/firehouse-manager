package com.volytica.activity.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.ActivityGetActivities;

@Repository
public class ActivityDAOImpl implements ActivityDAO {
	
	@Autowired
	private SessionFactory sessionFactory;
	
	public List<ActivityGetActivities> getActivityList(){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetActivities> query = currentSession.createNativeQuery("EXEC usp_Activity_GetActivities", ActivityGetActivities.class);
		//query.setParameter("campaignId", campaignId);
		
		List<ActivityGetActivities> result = query.getResultList();
		
		return result;
	}
}
