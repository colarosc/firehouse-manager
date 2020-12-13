package com.volytica.settings.dao;

import java.util.List;

import com.volytica.model.storedprocedure.SettingsGetActivityTypes;

public interface ActivitySettingsDAO {

	public List<SettingsGetActivityTypes> getActivityTypes(int stationId);
}
