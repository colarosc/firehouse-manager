package com.fhm.staff.dao;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.StaffGetStaff;
import com.volytica.model.storedprocedure.StaffGetStaffDetail;
import com.volytica.model.storedprocedure.StaffGetStatus;
import com.volytica.model.storedprocedure.StaffGetStatusDetail;
import com.volytica.model.storedprocedure.StaffSaveStaff;
import com.volytica.model.storedprocedure.StaffSaveStaffStatus;
import com.volytica.security.SecurityConfig;

@Repository
public class StaffDAOImpl implements StaffDAO {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private SessionFactory sessionFactory;

	public List<StaffGetStaff> getStaff(String status, int stationId){
		
		log.info("Status: " + status);
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<StaffGetStaff> query = currentSession.createNativeQuery("EXEC usp_Staff_GetStaff :Status, :StationID", StaffGetStaff.class);
		query.setParameter("Status", status);
		query.setParameter("StationID", stationId);
		
		List<StaffGetStaff> result = query.getResultList();
		
		return result;
	}
	
	public StaffGetStaffDetail getStaffDetail(int staffId, int stationId){
		
		log.info("StaffID: " + staffId);
		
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
	
	public List<StaffGetStatus> getStaffStatus(int staffId, int stationId){
		
		log.info("StaffID: " + staffId);
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<StaffGetStatus> query = currentSession.createNativeQuery("EXEC usp_Staff_GetStaffStatus :StaffID, :StationID", StaffGetStatus.class);
		query.setParameter("StaffID", staffId);
		query.setParameter("StationID", stationId);
		
		List<StaffGetStatus> result = query.getResultList();
		
		return result;
	}
	
	public StaffGetStatusDetail getStaffStatusDetail(int staffStatusId, int stationId){
		
		log.info("StaffStatusID: " + staffStatusId);
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<StaffGetStatusDetail> query = currentSession.createNativeQuery("EXEC usp_Staff_GetStaffStatusDetail :StaffStatusID, :StationID", StaffGetStatusDetail.class);
		query.setParameter("StaffStatusID", staffStatusId);
		query.setParameter("StationID", stationId);
		
		try {
			StaffGetStatusDetail result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}
	
	public StaffSaveStaff saveStaff(StaffSaveStaff staffSaveStaff){
		
		log.info(staffSaveStaff.toString());
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<StaffSaveStaff> query = currentSession.createNativeQuery("EXEC usp_Staff_SaveStaff :StaffID, :FirstName, :LastName, :Prefix, :Suffix, :MI, :Username, :StationID", StaffSaveStaff.class);
		query.setParameter("StaffID", staffSaveStaff.getStaffId());
		query.setParameter("FirstName", staffSaveStaff.getFirstName());
		query.setParameter("LastName", staffSaveStaff.getLastName());
		query.setParameter("Prefix", staffSaveStaff.getPrefix());
		query.setParameter("Suffix", staffSaveStaff.getSuffix());
		query.setParameter("MI", staffSaveStaff.getMi());
		query.setParameter("Username", staffSaveStaff.getUsername());
		query.setParameter("StationID", staffSaveStaff.getStationId());
		
		try {
			StaffSaveStaff result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}
	
	public StaffSaveStaffStatus saveStaffStatus(StaffSaveStaffStatus staffSaveStaffStatus){
		
		log.info(staffSaveStaffStatus.toString());
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<StaffSaveStaffStatus> query = currentSession.createNativeQuery("EXEC usp_Staff_SaveStaffStatus :StaffStatusID, :StaffID, :Status, :EffectiveStart, :EffectiveEnd, :Username, :StationID", StaffSaveStaffStatus.class);
		query.setParameter("StaffStatusID", staffSaveStaffStatus.getStaffStatusId());
		query.setParameter("StaffID", staffSaveStaffStatus.getStaffId());
		query.setParameter("Status", null);
		query.setParameter("EffectiveStart", staffSaveStaffStatus.getEffectiveStart());
		query.setParameter("EffectiveEnd", staffSaveStaffStatus.getEffectiveEnd());
		query.setParameter("Username", staffSaveStaffStatus.getUsername());
		query.setParameter("StationID", staffSaveStaffStatus.getStationId());
		
		try {
			StaffSaveStaffStatus result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}
}