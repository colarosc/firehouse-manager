package com.volytica.settings.service;

import java.util.List;

import com.volytica.model.storedprocedure.SettingsGetLookupListValues;
import com.volytica.model.storedprocedure.SettingsSaveLookupListValue;

public interface LookupListSettingsService {
	public List<SettingsGetLookupListValues> getLookupListValues(SettingsGetLookupListValues lookupList);
	public SettingsGetLookupListValues getLookupListValue(SettingsGetLookupListValues lookupList);
	public SettingsSaveLookupListValue saveLookupListValue(SettingsSaveLookupListValue lookupList);
	public List<SettingsGetLookupListValues> getLookupListAll(SettingsGetLookupListValues lookupList);
}
