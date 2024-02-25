package com.volytica.settings.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.model.storedprocedure.SettingsGetLookupListValues;
import com.volytica.model.storedprocedure.SettingsSaveLookupListValue;

@Repository
public class LookupListSettingsServiceImpl implements LookupListSettingsService {

	@Autowired
	private com.volytica.settings.dao.LookupListSettingsDAO lookupListSettings;
	
	@Override
	@Transactional
	public List<SettingsGetLookupListValues> getLookupListValues(SettingsGetLookupListValues lookupList) {
	
		return lookupListSettings.getLookupListValues(lookupList);
	}

	@Override
	@Transactional
	public SettingsGetLookupListValues getLookupListValue(SettingsGetLookupListValues lookupList) {
		
		return lookupListSettings.getLookupListValue(lookupList);
	}

	@Override
	@Transactional
	public SettingsSaveLookupListValue saveLookupListValue(SettingsSaveLookupListValue lookupList) {
		
		return lookupListSettings.saveLookupListValue(lookupList);
	}
}
