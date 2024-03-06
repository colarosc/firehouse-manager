package com.volytica.settings.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fhm.generic.dao.GenericDAO;
import com.volytica.model.storedprocedure.SettingsGetActivityTypes;
import com.volytica.model.storedprocedure.SettingsGetAssignments;
import com.volytica.model.storedprocedure.SettingsGetPositions;
import com.volytica.model.storedprocedure.SettingsSaveActivityType;
import com.volytica.security.SecurityConfig;

@Service
@Transactional
@SuppressWarnings({"rawtypes","unchecked"})
public class ActivitySettingsServiceImpl implements ActivitySettingsService {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private GenericDAO genericDAO;
	
	@Override
	public List<SettingsGetActivityTypes> getActivityTypes(SettingsGetActivityTypes activityTypes) {
		
		String query = "EXEC usp_Settings_GetActivityTypes :StationID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("StationID", activityTypes.getStationId());
		
		return genericDAO.getAllResults(activityTypes.getClass(), query, parameters);
	}

	@Override
	public SettingsGetActivityTypes getActivityType(SettingsGetActivityTypes activityTypes) {
		
		String query = "EXEC usp_Settings_GetActivityTypes :StationID, :ActivityTypeID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("StationID", activityTypes.getStationId());
		parameters.put("ActivityTypeID", activityTypes.getActivityTypeId());
		
		return (SettingsGetActivityTypes) genericDAO.getSingelResult(activityTypes.getClass(), query, parameters);
	}

	@Override
	public SettingsSaveActivityType saveActivityType(SettingsSaveActivityType activityType) {
		
		String query = "EXEC usp_Settings_SaveActivityType :ActivityTypeID, :ActivityType, :IsIncident, :EffectiveStart, :EffectiveEnd, :StationID, :Username, :FireIncidentNumberRequired, :EMSIncidentNumberRequired";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("ActivityTypeID", activityType.getActivityTypeId());
		parameters.put("ActivityType", activityType.getActivityType());
		parameters.put("IsIncident", activityType.getIsIncident());
		parameters.put("EffectiveStart", activityType.getEffectiveStart());
		parameters.put("EffectiveEnd", activityType.getEffectiveEnd());
		parameters.put("StationID", activityType.getStationId());
		parameters.put("Username", null);
		parameters.put("FireIncidentNumberRequired", activityType.getFireIncidentNumberRequired());
		parameters.put("EMSIncidentNumberRequired", activityType.getEmsIncidentNumberRequired());
		
		return (SettingsSaveActivityType) genericDAO.getSingelResult(activityType.getClass(), query, parameters);
	}

	@Override
	public List<SettingsGetAssignments> getAllApparatus(SettingsGetAssignments apparatus) {
		
		String query = "usp_Settings_GetAssignments NULL, 1, :StationID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("StationID", apparatus.getStationId());
		
		return genericDAO.getAllResults(apparatus.getClass(), query, parameters);
	}

	@Override
	public List<SettingsGetAssignments> getAssignments(SettingsGetAssignments assignments) {
		
		String query = "usp_Settings_GetAssignments NULL, 0, :StationID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("StationID", assignments.getStationId());
		
		return genericDAO.getAllResults(assignments.getClass(), query, parameters);
	}

	@Override
	public SettingsGetAssignments getApparatus(SettingsGetAssignments apparatus) {
		
		String query = "usp_Settings_GetAssignments :AssingmentID, 1, :StationID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("AssignmentID", apparatus.getAssignmentId());
		parameters.put("StationID", apparatus.getStationId());
		
		return (SettingsGetAssignments) genericDAO.getSingelResult(apparatus.getClass(), query, parameters);
	}

	@Override
	public SettingsGetAssignments getAssignment(SettingsGetAssignments assignment) {
		
		String query = "usp_Settings_GetAssignments :AssingmentID, 0, :StationID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("AssignmentID", assignment.getAssignmentId());
		parameters.put("StationID", assignment.getStationId());
		
		return (SettingsGetAssignments) genericDAO.getSingelResult(assignment.getClass(), query, parameters);
	}

	@Override
	public List<SettingsGetPositions> getPositions(SettingsGetPositions positions) {

		String query = "";
		Map<String, Object> parameters = new HashMap<String, Object>();
		//parameters.put("StationID", assignments.getStationId());
		
		return null;
	}

	@Override
	public SettingsGetPositions getPosition(SettingsGetPositions position) {

		String query = "";
		Map<String, Object> parameters = new HashMap<String, Object>();
		//parameters.put("StationID", assignments.getStationId());
		
		return null;
	}
}
