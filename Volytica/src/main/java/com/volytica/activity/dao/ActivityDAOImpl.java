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
import com.volytica.model.storedprocedure.ActivityGetActivityTypes;
import com.volytica.model.storedprocedure.ActivityGetAssignedStaff;
import com.volytica.model.storedprocedure.ActivityGetIncidentApparatus;
import com.volytica.model.storedprocedure.ActivityGetIncidentPositions;
import com.volytica.model.storedprocedure.ActivityGetIncidentRoles;
import com.volytica.model.storedprocedure.ActivityGetIncidentStaff;
import com.volytica.security.SecurityConfig;

@Repository
public class ActivityDAOImpl implements ActivityDAO {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private SessionFactory sessionFactory;
	
	public List<ActivityGetActivities> getActivityList(ActivityGetActivities activity){
		
		log.debug("Locked: " + activity.getLocked().toString());
		log.debug("StationID: " + activity.getDefaultStationId());
		
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetActivities> query = currentSession.createNativeQuery("EXEC usp_Activity_GetActivities :ActivityID, :IncidentNumber, :Locked, :ActivityType, :StartDate, :EndDate, :StationID", ActivityGetActivities.class);
		query.setParameter("ActivityID", activity.getActivityId());
		query.setParameter("IncidentNumber", activity.getIncidentNumber());
		query.setParameter("Locked", activity.getLocked());
		query.setParameter("ActivityType", activity.getActivityType());
		query.setParameter("StartDate", activity.getStartDate());
		query.setParameter("EndDate", activity.getEndDate());
		query.setParameter("StationID", activity.getDefaultStationId());
		
		log.debug("Activity ID: " + activity.getActivityId() );
		log.debug("Incident Number: " + activity.getIncidentNumber());
		log.debug("Locked: " + activity.getLocked());
		log.debug("ActivityType: " + activity.getActivityType());
		log.debug("StartDate: " + activity.getStartDate());
		log.debug("EndDate: " + activity.getEndDate());
		log.debug("Station ID: " + activity.getDefaultStationId());
		
		List<ActivityGetActivities> result = query.getResultList();
		
		return result;
	}
	
	public ActivityGetActivityDetail getActivityDetail(int activityId, int stationId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetActivityDetail> query = currentSession.createNativeQuery("EXEC usp_Activity_GetActivityDetail :ActivityID, :StationID", ActivityGetActivityDetail.class);
		query.setParameter("ActivityID", activityId);
		query.setParameter("StationID", stationId);
		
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
	
	public List<ActivityGetIncidentStaff> getIncidentStaff(int activityId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetIncidentStaff> query = currentSession.createNativeQuery("EXEC usp_Activity_GetIncidentStaff :ActivityID", ActivityGetIncidentStaff.class);
		query.setParameter("ActivityID", activityId);
		
		List<ActivityGetIncidentStaff> result = query.getResultList();
		
		return result;
	}
	
	public List<ActivityGetAssignedStaff> getAssignedStaff(int activityId, int stationId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetAssignedStaff> query = currentSession.createNativeQuery("EXEC usp_Activity_GetAssignedStaff :ActivityID, :StationID", ActivityGetAssignedStaff.class);
		query.setParameter("ActivityID", activityId);
		query.setParameter("StationID", stationId);
		
		List<ActivityGetAssignedStaff> result = query.getResultList();
		
		return result;
	}

	public List<ActivityGetIncidentRoles> getIncidentRoles(int activityId, int stationId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetIncidentRoles> query = currentSession.createNativeQuery("EXEC usp_Activity_GetIncidentRoles :ActivityID, :StationID", ActivityGetIncidentRoles.class);
		query.setParameter("ActivityID", activityId);
		query.setParameter("StationID", stationId);
		
		List<ActivityGetIncidentRoles> result = query.getResultList();
		
		return result;
	}
	
	public List<ActivityGetActivityTypes> getActivityTypes(int activityId, int stationId, Integer isIncident) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetActivityTypes> query = currentSession.createNativeQuery("EXEC usp_Activity_GetActivityTypes :ActivityID, :StationID, :IsIncident", ActivityGetActivityTypes.class);
		query.setParameter("ActivityID", activityId);
		query.setParameter("StationID", stationId);
		query.setParameter("IsIncident", isIncident);
		
		List<ActivityGetActivityTypes> result = query.getResultList();
		
		return result;
	}
}
