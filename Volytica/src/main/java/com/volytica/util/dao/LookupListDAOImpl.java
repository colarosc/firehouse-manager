package com.volytica.util.dao;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.LookupList;
import com.volytica.model.storedprocedure.LookupListGetListValues;
import com.volytica.security.SecurityConfig;

@Repository
public class LookupListDAOImpl implements LookupListDAO {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public List<LookupList> getLookupList(String module, String list) {
		
		log.debug("Module: " + module);
		log.debug("List: " + list);
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<LookupList> query = currentSession.createNativeQuery("EXEC usp_LookupList_GetListValues :module, :list", LookupList.class);
		query.setParameter("module", module);
		query.setParameter("list", list);
		
		List<LookupList> lookupLists = query.getResultList();
		
		return lookupLists;
		
	}

	@Override
	public List<LookupListGetListValues> getLookupList(String module, String list, String useDate) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<LookupListGetListValues> query = currentSession.createNativeQuery("EXEC usp_LookupList_GetListValues :module, :list, :useDate", LookupListGetListValues.class);
		query.setParameter("module", module);
		query.setParameter("list", list);
		query.setParameter("useDate", useDate);
		
		List<LookupListGetListValues> result = query.getResultList();
		
		return result;
	}
}
