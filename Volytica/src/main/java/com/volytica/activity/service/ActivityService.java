package com.volytica.activity.service;

import java.util.List;

import com.volytica.model.storedprocedure.ActivityAssignRole;
import com.volytica.model.storedprocedure.ActivityAssignStaff;
import com.volytica.model.storedprocedure.ActivityDeleteActivity;
import com.volytica.model.storedprocedure.ActivityExportIncidentData;
import com.volytica.model.storedprocedure.ActivityGetActivities;
import com.volytica.model.storedprocedure.ActivityGetActivityDetail;
import com.volytica.model.storedprocedure.ActivityGetActivityImportDetail;
import com.volytica.model.storedprocedure.ActivityGetActivityImports;
import com.volytica.model.storedprocedure.ActivityGetActivityListWithRoles;
import com.volytica.model.storedprocedure.ActivityGetActivityTypes;
import com.volytica.model.storedprocedure.ActivityGetAssignedStaff;
import com.volytica.model.storedprocedure.ActivityGetIncidentApparatus;
import com.volytica.model.storedprocedure.ActivityGetIncidentAssignments;
import com.volytica.model.storedprocedure.ActivityGetIncidentPositions;
import com.volytica.model.storedprocedure.ActivityGetIncidentRoles;
import com.volytica.model.storedprocedure.ActivityGetIncidentStaff;
import com.volytica.model.storedprocedure.ActivityGetIncompleteNFIRS;
import com.volytica.model.storedprocedure.ActivityGetNonIncidentStaff;
import com.volytica.model.storedprocedure.ActivityLockActivity;
import com.volytica.model.storedprocedure.ActivitySaveActivity;
import com.volytica.model.storedprocedure.ActivityUnassignStaff;
import com.volytica.model.storedprocedure.ActivityUnlockActivity;

public interface ActivityService {
	public List<ActivityGetActivities> getActivityList(ActivityGetActivities activity);
	public ActivityGetActivityDetail getActivityDetail(int activityId, int stationId);
	public ActivityLockActivity lockActivity(int activityId, int stationId, String userName);
	public ActivityUnlockActivity unlockActivity(int activityId, int stationId, String userName);
	public List<ActivityGetIncidentApparatus> getIncidentApparatus(int activityId);
	public List<ActivityGetIncidentPositions> getIncidentPositions(int activityId, int stationId);
	public List<ActivityGetIncidentStaff> getIncidentStaff(int activityId);
	public List<ActivityGetNonIncidentStaff> getNonIncidentStaff(int activityId);
	public List<ActivityGetNonIncidentStaff> getNonIncidentStaff(int activityId, String recentActivity);
	public List<ActivityGetAssignedStaff> getAssignedStaff(int activityId, int stationId);
	public List<ActivityGetIncidentRoles> getIncidentRoles(int activityId, int stationId);
	public List<ActivityGetActivityTypes> getIncidentTypes(int activityId, int stationId);
	public List<ActivityGetActivityTypes> getNonIncidentTypes(int activityId, int stationId);
	public ActivitySaveActivity saveActivity(ActivitySaveActivity activity);
	public ActivityAssignStaff assignStaffToActivity(ActivityAssignStaff assignment);
	public ActivityUnassignStaff unassignStaffToActivity(ActivityUnassignStaff assignment);
	public ActivityAssignRole assignStaffToRole(ActivityAssignRole role);
	public ActivityDeleteActivity deleteActivity(int activityId, int stationId, String userName);
	public List<ActivityGetIncidentAssignments> getIncidentAssignments(int activityId);
	public ActivityGetActivityImportDetail getActivityImportDetail(Integer activityImportId, int stationId);
	public List<ActivityGetActivityImports> getActivityImportList(ActivityGetActivityImports activityImport);
	public List<ActivityGetActivityListWithRoles> getActivityListWithRoles(Integer stationId);
	public List<ActivityExportIncidentData> exportIncidentDataExcel(int stationId);
}