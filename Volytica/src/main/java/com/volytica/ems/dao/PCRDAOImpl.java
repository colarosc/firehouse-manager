package com.volytica.ems.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.EMSGetBilledPCRs;
import com.volytica.model.storedprocedure.EMSGetIncompletePCRs;
import com.volytica.model.storedprocedure.EMSGetMissingPCRs;
import com.volytica.model.storedprocedure.EMSGetPCRs;

@Repository
public class PCRDAOImpl implements PCRDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	
	@Override
	public List<EMSGetPCRs> getPCRs(String pcrId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetPCRs> query = currentSession.createNativeQuery("EXEC usp_EMS_GetPCRs :PCRID", EMSGetPCRs.class);
		query.setParameter("PCRID", pcrId);
		
		List<EMSGetPCRs> pcrList = query.getResultList();
		
		return pcrList;
	}


	@Override
	public List<EMSGetMissingPCRs> getMissingPCRs() {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetMissingPCRs> query = currentSession.createNativeQuery("EXEC usp_EMS_GetMissingPCRs", EMSGetMissingPCRs.class);
		
		List<EMSGetMissingPCRs> missingPCRList = query.getResultList();
		
		return missingPCRList;
	}

	@Override
	public List<EMSGetIncompletePCRs> getIncompletePCRs() {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetIncompletePCRs> query = currentSession.createNativeQuery("EXEC usp_EMS_GetIncompletePCRs", EMSGetIncompletePCRs.class);
		
		List<EMSGetIncompletePCRs> incompletePCRList = query.getResultList();
		
		return incompletePCRList;
	}


	@Override
	public List<EMSGetBilledPCRs> getBilledPCRs() {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<EMSGetBilledPCRs> query = currentSession.createNativeQuery("EXEC usp_EMS_GetBilledPCRs", EMSGetBilledPCRs.class);
		
		List<EMSGetBilledPCRs> billedPCRList = query.getResultList();
		
		return billedPCRList;
	}
}
