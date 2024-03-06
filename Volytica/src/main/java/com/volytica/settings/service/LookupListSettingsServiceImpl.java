package com.volytica.settings.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fhm.generic.dao.GenericDAO;
import com.volytica.model.storedprocedure.SettingsGetLookupListValues;
import com.volytica.model.storedprocedure.SettingsSaveLookupListValue;
import com.volytica.security.SecurityConfig;

@Service
@Transactional
@SuppressWarnings({"rawtypes","unchecked"})
public class LookupListSettingsServiceImpl implements LookupListSettingsService {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private GenericDAO genericDAO;
	
	@Override
	public List<SettingsGetLookupListValues> getLookupListValues(SettingsGetLookupListValues lookupList) {
	
		String query = "EXEC usp_Settings_GetLookupListValues NULL, :Module, :List, :StationID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("Module", lookupList.getModule());
		parameters.put("List", lookupList.getList());
		parameters.put("StationID", lookupList.getStationId());
		
		return genericDAO.getAllResults(lookupList.getClass(), query, parameters);
	}

	@Override
	public SettingsGetLookupListValues getLookupListValue(SettingsGetLookupListValues lookupList) {
		
		String query = "EXEC usp_Settings_GetLookupListValues :LookupListID, NULL, NULL, :StationID";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("LookupListID", lookupList.getLookupListId());
		parameters.put("StationID", lookupList.getStationId());
		
		return (SettingsGetLookupListValues) genericDAO.getSingelResult(lookupList.getClass(), query, parameters);
	}

	@Override
	public SettingsSaveLookupListValue saveLookupListValue(SettingsSaveLookupListValue lookupList) {
		
		String query = "EXEC usp_Settings_SaveLookupListValue :LookupListID, :Module, :List, :ListCode, :ListValue, :StartDate, :EndDate, :StationID, :Username";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("LookupListID", lookupList.getLookupListId());
		parameters.put("Module", lookupList.getModule());
		parameters.put("List", lookupList.getList());
		parameters.put("ListCode", lookupList.getListCode());
		parameters.put("ListValue", lookupList.getListValue());
		parameters.put("StartDate", lookupList.getStartDate());
		parameters.put("EndDate", lookupList.getEndDate());
		parameters.put("StationID", lookupList.getStationId());
		parameters.put("Username", lookupList.getUsername());
		
		return (SettingsSaveLookupListValue) genericDAO.getSingelResult(lookupList.getClass(), query, parameters);
	}
}
