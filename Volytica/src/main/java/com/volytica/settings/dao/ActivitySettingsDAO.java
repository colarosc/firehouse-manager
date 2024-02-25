package com.volytica.settings.dao;

import java.util.List;

import com.volytica.model.storedprocedure.SettingsGetActivityTypes;
import com.volytica.model.storedprocedure.SettingsSaveActivityType;

public interface ActivitySettingsDAO {

	public List<SettingsGetActivityTypes> getActivityTypes(SettingsGetActivityTypes activityTypes);
	public SettingsGetActivityTypes getActivityType(SettingsGetActivityTypes activityTypes);
	public SettingsSaveActivityType saveActivityType(SettingsSaveActivityType activityType);
}
