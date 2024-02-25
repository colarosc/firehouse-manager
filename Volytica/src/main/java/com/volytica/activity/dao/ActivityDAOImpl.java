package com.volytica.activity.dao;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.ActivityAssignRole;
import com.volytica.model.storedprocedure.ActivityAssignStaff;
import com.volytica.model.storedprocedure.ActivityDeleteActivity;
import com.volytica.model.storedprocedure.ActivityGetActivities;
import com.volytica.model.storedprocedure.ActivityGetActivityDetail;
import com.volytica.model.storedprocedure.ActivityGetActivityImportDetail;
import com.volytica.model.storedprocedure.ActivityGetActivityImports;
import com.volytica.model.storedprocedure.ActivityGetActivityTypes;
import com.volytica.model.storedprocedure.ActivityGetAssignedStaff;
import com.volytica.model.storedprocedure.ActivityGetIncidentApparatus;
import com.volytica.model.storedprocedure.ActivityGetIncidentAssignments;
import com.volytica.model.storedprocedure.ActivityGetIncidentPositions;
import com.volytica.model.storedprocedure.ActivityGetIncidentRoles;
import com.volytica.model.storedprocedure.ActivityGetIncidentStaff;
import com.volytica.model.storedprocedure.ActivityGetNonIncidentStaff;
import com.volytica.model.storedprocedure.ActivityLockActivity;
import com.volytica.model.storedprocedure.ActivitySaveActivity;
import com.volytica.model.storedprocedure.ActivityUnassignStaff;
import com.volytica.model.storedprocedure.ActivityUnlockActivity;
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
		
		Query<ActivityGetActivities> query = currentSession.createNativeQuery("EXEC usp_Activity_GetActivities :ActivityID, :IncidentNumber, :Locked, :IsIncident, :StartDate, :EndDate, :StationID", ActivityGetActivities.class);
		query.setParameter("ActivityID", activity.getActivityId());
		query.setParameter("IncidentNumber", activity.getIncidentNumber());
		query.setParameter("Locked", activity.getLocked());
		query.setParameter("IsIncident", activity.getIsIncident());
		query.setParameter("StartDate", activity.getStartDate());
		query.setParameter("EndDate", activity.getEndDate());
		query.setParameter("StationID", activity.getDefaultStationId());
		
		log.debug("Activity ID: " + activity.getActivityId() );
		log.debug("Incident Number: " + activity.getIncidentNumber());
		log.debug("Locked: " + activity.getLocked());
		log.debug("IsIncident: " + activity.getIsIncident());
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
	
	public List<ActivityGetIncidentPositions> getIncidentPositions(int activityId, int stationId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetIncidentPositions> query = currentSession.createNativeQuery("EXEC usp_Activity_GetIncidentPositions :ActivityID, 1, 1, :StationID", ActivityGetIncidentPositions.class);
		query.setParameter("ActivityID", activityId);
		query.setParameter("StationID", stationId);
		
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
	
	public List<ActivityGetNonIncidentStaff> getNonIncidentStaff(int activityId, String recentActivity){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetNonIncidentStaff> query = currentSession.createNativeQuery("EXEC usp_Activity_GetNonIncidentStaff :ActivityID, :RecentActivity", ActivityGetNonIncidentStaff.class);
		query.setParameter("ActivityID", activityId);
		query.setParameter("RecentActivity", recentActivity);
		
		List<ActivityGetNonIncidentStaff> result = query.getResultList();
		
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
	
	public ActivityLockActivity lockActivity(int activityId, int stationId, String userName) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityLockActivity> query = currentSession.createNativeQuery("EXEC usp_Activity_LockActivity :ActivityID, :StationID, :Username", ActivityLockActivity.class);
		query.setParameter("ActivityID", activityId);
		query.setParameter("StationID", stationId);
		query.setParameter("Username", userName);
		
		try {
			ActivityLockActivity result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			ActivityLockActivity unknownError = new ActivityLockActivity();
			unknownError.setActivityId(activityId);
			unknownError.setReturnCode(1);
			unknownError.setReturnMessage("Error locking record.");
			
			log.error(e);
			
			return unknownError;
		}
	}
	
	public ActivityUnlockActivity unlockActivity(int activityId, int stationId, String userName) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityUnlockActivity> query = currentSession.createNativeQuery("EXEC usp_Activity_UnlockActivity :ActivityID, :StationID, :Username", ActivityUnlockActivity.class);
		query.setParameter("ActivityID", activityId);
		query.setParameter("StationID", stationId);
		query.setParameter("Username", userName);
		
		try {
			ActivityUnlockActivity result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			ActivityUnlockActivity unknownError = new ActivityUnlockActivity();
			unknownError.setActivityId(activityId);
			unknownError.setReturnCode(1);
			unknownError.setReturnMessage("Error locking record.");
			
			log.error(e);
			
			return unknownError;
		}
	}
	
	public ActivitySaveActivity saveActivity(ActivitySaveActivity activity) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivitySaveActivity> query = currentSession.createNativeQuery(""
				+ "EXEC usp_Activity_SaveActivity "
				+ "@ActivityID = :ActivityID,"
				+ "@ActivityDate = :ActivityDate,"
				+ "@ActivityTypeID = :ActivityTypeID,"
				+ "@FireIncidentNumber = :FireIncidentNumber,"
				+ "@EMSIncidentNumber = :EMSIncidentNumber,"
				+ "@IncidentLocation = :IncidentLocation,"
				+ "@City = :City,"
				+ "@Outcome = :Outcome,"
				+ "@Destination = :Destination,"
				+ "@ALS = :ALS,"
				+ "@Comment = :Comment,"
				+ "@PointHours = :PointHours,"
				+ "@Locked = :Locked,"
				+ "@IsDeleted = :IsDeleted,"
				+ "@Username = :Username,"
				+ "@StationID = :StationID,"
				+ "@IsIncident = :IsIncident",
				ActivitySaveActivity.class);
		query.setParameter("ActivityID", activity.getActivityId());
		query.setParameter("ActivityDate", activity.getActivityDate());
		query.setParameter("ActivityTypeID", activity.getActivityTypeId());
		query.setParameter("FireIncidentNumber", activity.getFireIncidentNumber());
		query.setParameter("EMSIncidentNumber", activity.getEmsIncidentNumber());
		query.setParameter("IncidentLocation", activity.getIncidentLocation());
		query.setParameter("City", activity.getCity());
		query.setParameter("Outcome", activity.getOutcome());
		query.setParameter("Destination", activity.getDestination());
		query.setParameter("ALS", activity.getAls());
		query.setParameter("PointHours", activity.getPointHours());
		query.setParameter("Comment", activity.getComment());
		query.setParameter("Locked", activity.getLocked());
		query.setParameter("IsDeleted", activity.getIsDeleted());
		query.setParameter("Username", activity.getUsername());
		query.setParameter("StationID", activity.getStationId());
		query.setParameter("IsIncident", activity.getIsIncident());
		
		try {
			ActivitySaveActivity result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			ActivitySaveActivity unknownError = new ActivitySaveActivity();
			unknownError.setActivityId(activity.getActivityId());
			unknownError.setReturnCode(1);
			unknownError.setReturnMessage("Error locking record.");
			
			log.error(e);
			
			return unknownError;
		}
	}
	
	public ActivityAssignStaff assignStaffToActivity(ActivityAssignStaff assignment) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityAssignStaff> query = currentSession.createNativeQuery("EXEC usp_Activity_AssignStaff :ActivityID, :StaffID, :AssignmentPositionID, :Override, :Username, :StationID", ActivityAssignStaff.class);
		query.setParameter("ActivityID", assignment.getActivityId());
		query.setParameter("StaffID", assignment.getStaffId());
		query.setParameter("AssignmentPositionID", assignment.getAssignmentPositionId());
		query.setParameter("Override", assignment.getOverride());
		query.setParameter("Username", assignment.getUsername());
		query.setParameter("StationID", assignment.getStationId());
		
		try {
			ActivityAssignStaff result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			ActivityAssignStaff unknownError = new ActivityAssignStaff();
			unknownError.setActivityId(assignment.getActivityId());
			unknownError.setReturnCode(1);
			unknownError.setReturnMessage("Error saving staff assignment.");
			
			log.error(e);
			
			return unknownError;
		}
	}
	
	public ActivityUnassignStaff unassignStaffToActivity(ActivityUnassignStaff assignment) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityUnassignStaff> query = currentSession.createNativeQuery("EXEC usp_Activity_UnassignStaff :ActivityID, :StaffID, :Username, :StationID", ActivityUnassignStaff.class);
		query.setParameter("ActivityID", assignment.getActivityId());
		query.setParameter("StaffID", assignment.getStaffId());
		query.setParameter("Username", assignment.getUsername());
		query.setParameter("StationID", assignment.getStationId());
		
		try {
			ActivityUnassignStaff result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			ActivityUnassignStaff unknownError = new ActivityUnassignStaff();
			unknownError.setActivityId(assignment.getActivityId());
			unknownError.setReturnCode(1);
			unknownError.setReturnMessage("Error saving staff assignment.");
			
			log.error(e);
			
			return unknownError;
		}
	}
	
	public ActivityAssignRole assignStaffToRole(ActivityAssignRole role) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityAssignRole> query = currentSession.createNativeQuery("EXEC usp_Activity_AssignRole :ActivityID, :StaffID, :RoleID, :Username, :StationID", ActivityAssignRole.class);
		query.setParameter("ActivityID", role.getActivityId());
		query.setParameter("StaffID", role.getStaffId());
		query.setParameter("RoleID", role.getRoleId());
		query.setParameter("Username", role.getUsername());
		query.setParameter("StationID", role.getStationId());
		
		try {
			ActivityAssignRole result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			ActivityAssignRole unknownError = new ActivityAssignRole();
			unknownError.setActivityId(role.getActivityId());
			unknownError.setReturnCode(1);
			unknownError.setReturnMessage("Error assigning staff to role.");
			
			log.error(e);
			
			return unknownError;
		}
	}
	
	public ActivityDeleteActivity deleteActivity(int activityId, int stationId, String userName) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityDeleteActivity> query = currentSession.createNativeQuery("EXEC usp_Activity_DeleteActivity :ActivityID, :StationID, :Username", ActivityDeleteActivity.class);
		query.setParameter("ActivityID", activityId);
		query.setParameter("StationID", stationId);
		query.setParameter("Username", userName);
		
		try {
			ActivityDeleteActivity result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			ActivityDeleteActivity unknownError = new ActivityDeleteActivity();
			unknownError.setActivityId(activityId);
			unknownError.setReturnCode(1);
			unknownError.setReturnMessage("Error locking record.");
			
			log.error(e);
			
			return unknownError;
		}
	}

	public List<ActivityGetIncidentAssignments> getIncidentAssignments(int activityId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetIncidentAssignments> query = currentSession.createNativeQuery("EXEC usp_Activity_GetIncidentAssignments :ActivityID", ActivityGetIncidentAssignments.class);
		query.setParameter("ActivityID", activityId);
		
		List<ActivityGetIncidentAssignments> result = query.getResultList();
		
		return result;
	}

	@Override
	public ActivityGetActivityImportDetail getActivityImportDetail(int activityImportId, int stationId) {
		
		log.debug("Activity Import ID: " + Integer.toString(activityImportId));
		log.debug("StationID: " + Integer.toString(stationId));
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetActivityImportDetail> query = currentSession.createNativeQuery("EXEC usp_Activity_GetActivityImportDetail :ActivityImportID, :StationID", ActivityGetActivityImportDetail.class);
		query.setParameter("ActivityImportID", activityImportId);
		query.setParameter("StationID", stationId);
		
		try {
			ActivityGetActivityImportDetail result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			ActivityGetActivityImportDetail unknownError = new ActivityGetActivityImportDetail();
			unknownError.setMessageText("No import data found.");;
			unknownError.setActivityId(activityImportId);
			unknownError.setStationId(stationId);
			unknownError.setReturnCode(1);
			
			log.error(e);
			
			return unknownError;
		}
	}
	
	public List<ActivityGetActivityImports> getActivityImportList(ActivityGetActivityImports activityImport){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<ActivityGetActivityImports> query = currentSession.createNativeQuery("EXEC usp_Activity_GetActivityImports :StartDate, :EndDate, :StationID", ActivityGetActivityImports.class);
		query.setParameter("StartDate", activityImport.getStartDate());
		query.setParameter("EndDate", activityImport.getEndDate());
		query.setParameter("StationID", activityImport.getStationId());
		
		log.debug("StartDate: " + activityImport.getStartDate());
		log.debug("EndDate: " + activityImport.getEndDate());
		log.debug("Station ID: " + activityImport.getStationId());
		
		List<ActivityGetActivityImports> result = query.getResultList();
		
		return result;
	}
}
