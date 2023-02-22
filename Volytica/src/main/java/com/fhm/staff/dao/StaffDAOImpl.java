package com.fhm.staff.dao;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.ActivityGetActivityDetail;
import com.volytica.model.storedprocedure.StaffGetStaff;
import com.volytica.model.storedprocedure.StaffGetStaffDetail;
import com.volytica.security.SecurityConfig;

@Repository
public class StaffDAOImpl implements StaffDAO {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private SessionFactory sessionFactory;

	public List<StaffGetStaff> getStaff(String status, int stationId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<StaffGetStaff> query = currentSession.createNativeQuery("EXEC usp_Staff_GetStaff :Status, :StationID", StaffGetStaff.class);
		query.setParameter("Status", status);
		query.setParameter("StationID", stationId);
		
		List<StaffGetStaff> result = query.getResultList();
		
		return result;
	}
	
	public StaffGetStaffDetail getStaffDetail(int staffId, int stationId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<StaffGetStaffDetail> query = currentSession.createNativeQuery("EXEC usp_Staff_GetStaffDetail :StaffID, :StationID", StaffGetStaffDetail.class);
		query.setParameter("StaffID", staffId);
		query.setParameter("StationID", stationId);
		
		try {
			StaffGetStaffDetail result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}
}