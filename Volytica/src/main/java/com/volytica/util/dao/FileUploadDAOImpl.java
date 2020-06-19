package com.volytica.util.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.model.storedprocedure.InterceptGetInterceptImportSettings;
import com.volytica.model.storedprocedure.InterceptSaveImportIntercept;

@Repository
public class FileUploadDAOImpl implements FileUploadDAO {
	
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	@Transactional
	public InterceptGetInterceptImportSettings getAlsInterceptImportSettings(int interceptImportSettingsId, int stationId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetInterceptImportSettings> query = currentSession.createNativeQuery("EXEC usp_Intercept_GetInterceptImportSettings :InterceptImportSettingsID, :StationID", InterceptGetInterceptImportSettings.class);
		query.setParameter("InterceptImportSettingsID", interceptImportSettingsId);
		query.setParameter("StationID", stationId);
		
		InterceptGetInterceptImportSettings result = query.getSingleResult();
		
		return result;
	}

	@Override
	@Transactional
	public InterceptSaveImportIntercept saveInterceptImport(InterceptSaveImportIntercept intercept) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptSaveImportIntercept> query = currentSession.createNativeQuery("EXEC usp_Intercept_SaveInterceptImport :ALSProvider, :InterceptDate, :PatientName, :Charge, :ExternalSourceID, :Username", InterceptSaveImportIntercept.class);
		query.setParameter("ALSProvider", intercept.getAlsProvider());
		query.setParameter("InterceptDate", intercept.getInterceptDate());
		query.setParameter("PatientName", intercept.getPatientName());
		query.setParameter("Charge", intercept.getCharge());
		query.setParameter("ExternalSourceID", intercept.getExternalSourceId());
		query.setParameter("Username", SecurityContextHolder.getContext().getAuthentication().getName());
		
		try {
			
			InterceptSaveImportIntercept result = query.getSingleResult();
			
			return result;
		} catch (Exception e) {
			
			return null;
		}
	}
	
}
