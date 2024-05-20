package com.volytica.activity.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fhm.generic.dao.GenericDAO;
import com.volytica.activity.dao.ActivityDAO;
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
import com.volytica.security.SecurityConfig;

@Service
@SuppressWarnings({"rawtypes","unchecked"})
public class ActivityServiceImpl implements ActivityService {

	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private GenericDAO genericDAO;
	
	@Autowired
	private ActivityDAO activityDAO;
	
	@Override
	@Transactional
	public List<ActivityGetActivities> getActivityList(ActivityGetActivities activity) {
		
		return activityDAO.getActivityList(activity);
	}
	
	@Override
	@Transactional
	public ActivityGetActivityDetail getActivityDetail(int activityId, int stationId) {
		
		return activityDAO.getActivityDetail(activityId, stationId);
	}
	
	@Override
	@Transactional
	public ActivityLockActivity lockActivity(int activityId, int stationId, String userName) {
		
		return activityDAO.lockActivity(activityId, stationId, userName);
	}
	
	@Override
	@Transactional
	public ActivityUnlockActivity unlockActivity(int activityId, int stationId, String userName) {
		
		return activityDAO.unlockActivity(activityId, stationId, userName);
	}

	@Override
	@Transactional
	public List<ActivityGetIncidentApparatus> getIncidentApparatus(int activityId) {
		
		return activityDAO.getIncidentApparatus(activityId);
	}
	
	@Override
	@Transactional
	public List<ActivityGetIncidentPositions> getIncidentPositions(int activityId, int stationId) {
		
		return activityDAO.getIncidentPositions(activityId, stationId);
	}
	
	@Override
	@Transactional
	public List<ActivityGetIncidentStaff> getIncidentStaff(int activityId) {
		
		return activityDAO.getIncidentStaff(activityId);
	}
	
	@Override
	@Transactional
	public List<ActivityGetNonIncidentStaff> getNonIncidentStaff(int activityId) {
		
		return activityDAO.getNonIncidentStaff(activityId,null);
	}
	
	@Override
	@Transactional
	public List<ActivityGetNonIncidentStaff> getNonIncidentStaff(int activityId, String recentActivity) {
		
		return activityDAO.getNonIncidentStaff(activityId,recentActivity);
	}

	@Override
	@Transactional
	public List<ActivityGetAssignedStaff> getAssignedStaff(int activityId, int stationId) {
		return activityDAO.getAssignedStaff(activityId, stationId);
		
	}

	@Override
	@Transactional
	public List<ActivityGetIncidentRoles> getIncidentRoles(int activityId, int stationId) {
		
		return activityDAO.getIncidentRoles(activityId, stationId);
	}

	@Override
	@Transactional
	public List<ActivityGetActivityTypes> getIncidentTypes(int activityId, int stationId) {
		
		int isIncident = 1;
		
		return activityDAO.getActivityTypes(activityId, stationId, isIncident);
	}
	
	@Override
	@Transactional
	public List<ActivityGetActivityTypes> getNonIncidentTypes(int activityId, int stationId) {
		
		int isIncident = 0;
		
		return activityDAO.getActivityTypes(activityId, stationId, isIncident);
	}
	
	@Override
	@Transactional
	public ActivitySaveActivity saveActivity(ActivitySaveActivity activity) {
		
		return activityDAO.saveActivity(activity);
	}
	
	@Override
	@Transactional
	public ActivityAssignStaff assignStaffToActivity(ActivityAssignStaff assignment) {
		
		return activityDAO.assignStaffToActivity(assignment);
	}
	
	@Override
	@Transactional
	public ActivityUnassignStaff unassignStaffToActivity(ActivityUnassignStaff assignment) {
		
		return activityDAO.unassignStaffToActivity(assignment);
	}
	
	@Override
	@Transactional
	public ActivityAssignRole assignStaffToRole(ActivityAssignRole role) {
		
		return activityDAO.assignStaffToRole(role);
	}
	
	@Override
	@Transactional
	public ActivityDeleteActivity deleteActivity(int activityId, int stationId, String userName) {
		
		return activityDAO.deleteActivity(activityId, stationId, userName);
	}
	
	@Override
	@Transactional
	public List<ActivityGetIncidentAssignments> getIncidentAssignments(int activityId) {
		
		return activityDAO.getIncidentAssignments(activityId);
	}
	
	@Override
	@Transactional
	public ActivityGetActivityImportDetail getActivityImportDetail(Integer activityImportId, int stationId) {
		if(activityImportId == null) {
			activityImportId = 0;
		}
		
		return activityDAO.getActivityImportDetail(activityImportId, stationId);
	}
	
	@Override
	@Transactional
	public List<ActivityGetActivityImports> getActivityImportList(ActivityGetActivityImports activityImport) {
		return activityDAO.getActivityImportList(activityImport);
	}
	
	@Override
	@Transactional
	public List<ActivityGetActivityListWithRoles> getActivityListWithRoles(Integer stationId) {
		
		String query = "EXEC usp_Activity_GetActivityListWithRoles :StationID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("StationID", stationId);
		
		return genericDAO.getAllResults(ActivityGetActivityListWithRoles.class, query, parameters);
	}

	@Override
	@Transactional
	public List<ActivityExportIncidentData> exportIncidentDataExcel(int stationId) {
		String query = "EXEC usp_Activity_ExportIncidentData :StationID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("StationID", stationId);
		
		ActivityExportIncidentData export = new ActivityExportIncidentData();
		
		List<ActivityExportIncidentData> incidentData = genericDAO.getAllResults(export.getClass(), query, parameters);
		
		return incidentData;
	}
}
