package com.volytica.settings.service;

import java.util.List;

import com.volytica.model.storedprocedure.SettingsGetActivityTypes;
import com.volytica.model.storedprocedure.SettingsGetAssignments;
import com.volytica.model.storedprocedure.SettingsGetPositions;
import com.volytica.model.storedprocedure.SettingsSaveActivityType;

public interface ActivitySettingsService {
	
	public List<SettingsGetActivityTypes> getActivityTypes(SettingsGetActivityTypes activityTypes);
	public SettingsGetActivityTypes getActivityType(SettingsGetActivityTypes activityTypes);
	public SettingsSaveActivityType saveActivityType(SettingsSaveActivityType activityType);
	public List<SettingsGetAssignments> getAllApparatus(SettingsGetAssignments apparatus);
	public List<SettingsGetAssignments> getAssignments(SettingsGetAssignments assignments);
	public SettingsGetAssignments getApparatus(SettingsGetAssignments apparatus);
	public SettingsGetAssignments getAssignment(SettingsGetAssignments assignment);
	public List<SettingsGetPositions> getPositions(SettingsGetPositions positions);
	public SettingsGetPositions getPosition(SettingsGetPositions position);
}
