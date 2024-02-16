package com.volytica.activity.dao;

import java.util.List;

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

public interface ActivityDAO {
	public List<ActivityGetActivities> getActivityList(ActivityGetActivities activity);
	public ActivityGetActivityDetail getActivityDetail(int activityId, int stationId);
	public List<ActivityGetIncidentApparatus> getIncidentApparatus(int activityId);
	public List<ActivityGetIncidentPositions> getIncidentPositions(int activityId, int stationId);
	public List<ActivityGetIncidentStaff> getIncidentStaff(int activityId);
	public List<ActivityGetNonIncidentStaff> getNonIncidentStaff(int activityId, String recentActivity);
	public List<ActivityGetAssignedStaff> getAssignedStaff(int activityId, int stationId);
	public List<ActivityGetIncidentRoles> getIncidentRoles(int activityId, int stationId);
	public List<ActivityGetActivityTypes> getActivityTypes(int activityId, int stationId, Integer isIncident);
	public ActivityLockActivity lockActivity(int activityId, int stationId, String userName);
	public ActivityUnlockActivity unlockActivity(int activityId, int stationId, String userName);
	public ActivitySaveActivity saveActivity(ActivitySaveActivity activity);
	public ActivityAssignStaff assignStaffToActivity(ActivityAssignStaff assignment);
	public ActivityUnassignStaff unassignStaffToActivity(ActivityUnassignStaff assignment);
	public ActivityAssignRole assignStaffToRole(ActivityAssignRole role);
	public ActivityDeleteActivity deleteActivity(int activityId, int stationId, String username);
	public List<ActivityGetIncidentAssignments> getIncidentAssignments(int activityId);
	public ActivityGetActivityImportDetail getActivityImportDetail(int activityImportId, int stationId );
	public List<ActivityGetActivityImports> getActivityImportList(ActivityGetActivityImports activityImport);
}
