package com.volytica.settings.service;

import java.util.List;

import com.volytica.model.storedprocedure.SettingsGetActivityTypes;

public interface ActivitySettingsService {
	
	public List<SettingsGetActivityTypes> getActivityTypes(int stationId);
}
