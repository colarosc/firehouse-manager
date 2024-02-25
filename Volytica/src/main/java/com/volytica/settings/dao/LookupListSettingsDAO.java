package com.volytica.settings.dao;

import java.util.List;

import com.volytica.model.storedprocedure.SettingsGetLookupListValues;
import com.volytica.model.storedprocedure.SettingsSaveLookupListValue;

public interface LookupListSettingsDAO {
	public List<SettingsGetLookupListValues> getLookupListValues(SettingsGetLookupListValues lookupList);
	public SettingsGetLookupListValues getLookupListValue(SettingsGetLookupListValues lookupList);
	public SettingsSaveLookupListValue saveLookupListValue(SettingsSaveLookupListValue lookupList);
}
