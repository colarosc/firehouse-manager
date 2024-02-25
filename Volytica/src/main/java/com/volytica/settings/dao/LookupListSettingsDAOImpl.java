package com.volytica.settings.dao;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.SettingsGetLookupListValues;
import com.volytica.model.storedprocedure.SettingsSaveLookupListValue;
import com.volytica.security.SecurityConfig;

@Repository
public class LookupListSettingsDAOImpl implements LookupListSettingsDAO {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<SettingsGetLookupListValues> getLookupListValues(SettingsGetLookupListValues lookupList) {
		
		Session currentSession = sessionFactory.getCurrentSession();
			
		Query<SettingsGetLookupListValues> query = currentSession.createNativeQuery("EXEC usp_Settings_GetLookupListValues NULL, :Module, :List, :StationID", SettingsGetLookupListValues.class);
		query.setParameter("Module", lookupList.getModule());
		query.setParameter("List", lookupList.getList());
		query.setParameter("StationID", lookupList.getStationId());
		
		List<SettingsGetLookupListValues> result = query.getResultList();
		
		return result;
	}
	
	@Override
	public SettingsGetLookupListValues getLookupListValue(SettingsGetLookupListValues lookupList) {
		
		Session currentSession = sessionFactory.getCurrentSession();
			
		Query<SettingsGetLookupListValues> query = currentSession.createNativeQuery("EXEC usp_Settings_GetLookupListValues :LookupListID, NULL, NULL, :StationID", SettingsGetLookupListValues.class);
		query.setParameter("LookupListID", lookupList.getLookupListId());
		query.setParameter("StationID", lookupList.getStationId());
		
		try {
			SettingsGetLookupListValues result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}
	
	@Override
	public SettingsSaveLookupListValue saveLookupListValue(SettingsSaveLookupListValue lookupList) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<SettingsSaveLookupListValue> query = currentSession.createNativeQuery("EXEC usp_Settings_SaveLookupListValue :LookupListID, :Module, :List, :ListCode, :ListValue, :StartDate, :EndDate, :StationID, :Username",SettingsSaveLookupListValue.class);
		query.setParameter("LookupListID", lookupList.getLookupListId());
		query.setParameter("Module", lookupList.getModule());
		query.setParameter("List", lookupList.getList());
		query.setParameter("ListCode", lookupList.getListCode());
		query.setParameter("ListValue", lookupList.getListValue());
		query.setParameter("StartDate", lookupList.getStartDate());
		query.setParameter("EndDate", lookupList.getEndDate());
		query.setParameter("StationID", lookupList.getStationId());
		query.setParameter("Username", lookupList.getUsername());
		
		log.info(lookupList.toString());
		
		try {
			SettingsSaveLookupListValue result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			SettingsSaveLookupListValue unknownError = new SettingsSaveLookupListValue();
			unknownError.setLookupListId(lookupList.getLookupListId());
			unknownError.setReturnCode(1);
			unknownError.setReturnMessage("Error creating/updating activity type.");
			
			log.error(e);
			
			return unknownError;
		}
	}
}
