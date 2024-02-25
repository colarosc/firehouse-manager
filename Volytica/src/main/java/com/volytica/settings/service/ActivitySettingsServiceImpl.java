package com.volytica.settings.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.model.storedprocedure.SettingsGetActivityTypes;
import com.volytica.model.storedprocedure.SettingsSaveActivityType;
import com.volytica.settings.dao.ActivitySettingsDAO;

@Service
public class ActivitySettingsServiceImpl implements ActivitySettingsService {
	
	@Autowired
	private ActivitySettingsDAO activitySettings; 
	
	@Override
	@Transactional
	public List<SettingsGetActivityTypes> getActivityTypes(SettingsGetActivityTypes activityTypes) {
		
		return activitySettings.getActivityTypes(activityTypes);
	}

	@Override
	@Transactional
	public SettingsGetActivityTypes getActivityType(SettingsGetActivityTypes activityTypes) {
		
		return activitySettings.getActivityType(activityTypes);
	}

	@Override
	@Transactional
	public SettingsSaveActivityType saveActivityType(SettingsSaveActivityType activityType) {
		
		return activitySettings.saveActivityType(activityType);
	}
}
