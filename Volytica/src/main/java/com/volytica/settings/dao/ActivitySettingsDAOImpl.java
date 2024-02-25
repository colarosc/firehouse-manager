package com.volytica.settings.dao;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.ActivityGetActivityDetail;
import com.volytica.model.storedprocedure.ActivitySaveActivity;
import com.volytica.model.storedprocedure.SettingsGetActivityTypes;
import com.volytica.model.storedprocedure.SettingsSaveActivityType;
import com.volytica.security.SecurityConfig;
import com.volytica.settings.dao.ActivitySettingsDAO;

@Repository
public class ActivitySettingsDAOImpl implements ActivitySettingsDAO {

	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<SettingsGetActivityTypes> getActivityTypes(SettingsGetActivityTypes activityTypes) {
		
		Session currentSession = sessionFactory.getCurrentSession();
			
		Query<SettingsGetActivityTypes> query = currentSession.createNativeQuery("EXEC usp_Settings_GetActivityTypes :StationID", SettingsGetActivityTypes.class);
		query.setParameter("StationID", activityTypes.getStationId());
		
		List<SettingsGetActivityTypes> result = query.getResultList();
		
		return result;
	}
	
	@Override
	public SettingsGetActivityTypes getActivityType(SettingsGetActivityTypes activityTypes) {
		
		Session currentSession = sessionFactory.getCurrentSession();
			
		Query<SettingsGetActivityTypes> query = currentSession.createNativeQuery("EXEC usp_Settings_GetActivityTypes :StationID, :ActivityTypeID", SettingsGetActivityTypes.class);
		query.setParameter("StationID", activityTypes.getStationId());
		query.setParameter("ActivityTypeID", activityTypes.getActivityTypeId());
		
		try {
			SettingsGetActivityTypes result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}
	
	/*@Override
	public SettingsGetActivityTypes getActivityType(SettingsGetActivityTypes activityTypes) {
		
		Session currentSession = sessionFactory.getCurrentSession();
			
		Query<SettingsGetActivityTypes> query = currentSession.createNativeQuery("EXEC usp_Settings_GetActivityTypes :StationID, :ActivityTypeID", SettingsGetActivityTypes.class);
		query.setParameter("StationID", activityTypes.getStationId());
		query.setParameter("ActivityTypeID", activityTypes.getActivityTypeId());
		
		try {
			SettingsGetActivityTypes result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}*/
	
	@Override
	public SettingsSaveActivityType saveActivityType(SettingsSaveActivityType activityType) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<SettingsSaveActivityType> query = currentSession.createNativeQuery("EXEC usp_Settings_SaveActivityType :ActivityTypeID, :ActivityType, :IsIncident, :EffectiveStart, :EffectiveEnd, :StationID, :Username, :FireIncidentNumberRequired, :EMSIncidentNumberRequired",SettingsSaveActivityType.class);
		query.setParameter("ActivityTypeID", activityType.getActivityTypeId());
		query.setParameter("ActivityType", activityType.getActivityType());
		query.setParameter("IsIncident", activityType.getIsIncident());
		query.setParameter("EffectiveStart", activityType.getEffectiveStart());
		query.setParameter("EffectiveEnd", activityType.getEffectiveEnd());
		query.setParameter("StationID", activityType.getStationId());
		query.setParameter("Username", null);
		query.setParameter("FireIncidentNumberRequired", activityType.getFireIncidentNumberRequired());
		query.setParameter("EMSIncidentNumberRequired", activityType.getEmsIncidentNumberRequired());
		
		try {
			SettingsSaveActivityType result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			SettingsSaveActivityType unknownError = new SettingsSaveActivityType();
			unknownError.setActivityTypeId(activityType.getActivityTypeId());
			unknownError.setReturnCode(1);
			unknownError.setReturnMessage("Error creating/updating activity type.");
			
			log.error(e);
			
			return unknownError;
		}
	}
}
