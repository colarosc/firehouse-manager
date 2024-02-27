package com.volytica.settings.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.fhm.generic.dao.GenericDAO;
import com.volytica.model.storedprocedure.SettingsGetLookupListValues;
import com.volytica.model.storedprocedure.SettingsSaveLookupListValue;
import com.volytica.security.SecurityConfig;

@Repository
public class LookupListSettingsServiceImpl implements LookupListSettingsService {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);

	@Autowired
	private com.volytica.settings.dao.LookupListSettingsDAO lookupListSettings;
	
	@Autowired
	private GenericDAO genericDAO;
	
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
	
	@Override
	@Transactional
	public List<SettingsGetLookupListValues> getLookupListAll(SettingsGetLookupListValues lookupList){
		
		String query = "EXEC usp_Settings_GetLookupListValues NULL, :Module, :List, :StationID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("Module", lookupList.getModule());
		parameters.put("List", lookupList.getList());
		parameters.put("StationID", lookupList.getStationId());
		
		return genericDAO.getAllResults(lookupList.getClass(), query, parameters);
	}
}
