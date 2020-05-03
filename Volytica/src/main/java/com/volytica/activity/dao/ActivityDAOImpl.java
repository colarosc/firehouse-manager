package com.volytica.activity.dao;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.ActivityGetActivities;
import com.volytica.model.storedprocedure.ActivityGetActivityDetail;
import com.volytica.model.storedprocedure.ActivityGetIncidentApparatus;
import com.volytica.model.storedprocedure.ActivityGetIncidentPositions;
import com.volytica.security.SecurityConfig;

@Repository
public class ActivityDAOImpl implements ActivityDAO {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private SessionFactory sessionFactory;
	
	public List<ActivityGetActivities> getActivityList(ActivityGetActivities activity){
		
		log.debug("Locked: " + activity.getLocked().toString());
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetActivities> query = currentSession.createNativeQuery("EXEC usp_Activity_GetActivities :ActivityID, :IncidentNumber, :Locked, :ActivityType, :StartDate, :EndDate", ActivityGetActivities.class);
		query.setParameter("ActivityID", activity.getActivityId());
		query.setParameter("IncidentNumber", activity.getIncidentNumber());
		query.setParameter("Locked", activity.getLocked());
		query.setParameter("ActivityType", activity.getActivityType());
		query.setParameter("StartDate", activity.getStartDate());
		query.setParameter("EndDate", activity.getEndDate());
		
		
		List<ActivityGetActivities> result = query.getResultList();
		
		return result;
	}
	
	public ActivityGetActivityDetail getActivityDetail(int activityId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetActivityDetail> query = currentSession.createNativeQuery("EXEC usp_Activity_GetActivityDetail :ActivityID", ActivityGetActivityDetail.class);
		query.setParameter("ActivityID", activityId);
		
		try {
			ActivityGetActivityDetail result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}
	
	public List<ActivityGetIncidentApparatus> getIncidentApparatus(int activityId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetIncidentApparatus> query = currentSession.createNativeQuery("EXEC usp_Activity_GetIncidentApparatus :ActivityID", ActivityGetIncidentApparatus.class);
		query.setParameter("ActivityID", activityId);
		
		List<ActivityGetIncidentApparatus> result = query.getResultList();
		
		return result;
	}
	
	public List<ActivityGetIncidentPositions> getIncidentPositions(int activityId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetIncidentPositions> query = currentSession.createNativeQuery("EXEC usp_Activity_GetIncidentPositions :ActivityID", ActivityGetIncidentPositions.class);
		query.setParameter("ActivityID", activityId);
		
		List<ActivityGetIncidentPositions> result = query.getResultList();
		
		return result;
	}
}
