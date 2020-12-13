package com.volytica.settings.dao;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.SettingsGetActivityTypes;
import com.volytica.security.SecurityConfig;
import com.volytica.settings.dao.ActivitySettingsDAO;

@Repository
public class ActivitySettingsDAOImpl implements ActivitySettingsDAO {

	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<SettingsGetActivityTypes> getActivityTypes(int stationId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
			
		Query<SettingsGetActivityTypes> query = currentSession.createNativeQuery("EXEC usp_Settings_GetActivityTypes :StationID", SettingsGetActivityTypes.class);
		query.setParameter("StationID", stationId);
		
		List<SettingsGetActivityTypes> result = query.getResultList();
		
		return result;
	}
}
