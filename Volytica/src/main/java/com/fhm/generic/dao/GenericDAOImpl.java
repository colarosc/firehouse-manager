package com.fhm.generic.dao;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.security.SecurityConfig;

@Repository
public class GenericDAOImpl<T> implements GenericDAO<T> {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public List<T> getAllResults(Class<T> type, String nativeQuery, Map<String, Object> parameters) {
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<T> query = currentSession.createNativeQuery(nativeQuery, type);
		
		for(Entry<String, Object> parms : parameters.entrySet()) {
			query.setParameter(parms.getKey(), parms.getValue());
			log.info(parms.getKey() + ":" + parms.getValue());
		}
		
		try {
			log.info("CLASS PROPERTIES: " + type.toString());
		} catch (Exception e){
			log.info("*** CLASS DOES NOT HAVE toString() METHOD");
		}
		
		return query.getResultList();
	}

	@Override
	public T getSingelResult(Class<T> type, String nativeQuery, Map<String, Object> parameters) {
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<T> query = currentSession.createNativeQuery(nativeQuery, type);
		
		for(Entry<String, Object> parms : parameters.entrySet()) {
			query.setParameter(parms.getKey(), parms.getValue());
			log.info(parms.getKey() + ":" + parms.getValue());
		}
		
		try {
			log.info("CLASS PROPERTIES: " + type.toString());
		} catch (Exception e){
			log.info("*** CLASS DOES NOT HAVE toString() METHOD");
		}
		
		try {
			T result = query.getSingleResult();
			return (T)result;
		} catch (Exception e) {
//			GenericWriteReturn unknownError = new GenericWriteReturn();
//			unknownError.setId(0);
//			unknownError.setReturnMessage("Unable to execute query.");;
//			unknownError.setReturnCode(1);
			
			log.error(e);
			
			return null;
		}
	}
}
