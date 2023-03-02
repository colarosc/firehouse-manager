package com.fhm.staff.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fhm.staff.dao.StaffDAO;
import com.volytica.model.storedprocedure.StaffGetStaff;
import com.volytica.model.storedprocedure.StaffGetStaffDetail;
import com.volytica.model.storedprocedure.StaffGetStatus;
import com.volytica.model.storedprocedure.StaffGetStatusDetail;
import com.volytica.model.storedprocedure.StaffSaveStaff;
import com.volytica.model.storedprocedure.StaffSaveStaffStatus;

@Service
public class StaffServiceImpl implements StaffService {

	@Autowired
	private StaffDAO staffDAO; 
	
	@Override
	@Transactional
	public List<StaffGetStaff> getStaff(String status, int stationId) {
		
		return staffDAO.getStaff(status, stationId);
	}

	@Override
	@Transactional
	public StaffGetStaffDetail getStaffDetail(int staffId, int stationId) {
		
		return staffDAO.getStaffDetail(staffId, stationId);
	}

	@Override
	@Transactional
	public List<StaffGetStatus> getStaffStatus(int staffId, int stationId) {
		
		return staffDAO.getStaffStatus(staffId, stationId);
	}

	@Override
	@Transactional
	public StaffGetStatusDetail getStaffStatusDetail(int staffStatusId, int stationId) {
		
		return staffDAO.getStaffStatusDetail(staffStatusId, stationId);
	}
	
	@Override
	@Transactional
	public StaffSaveStaff saveStaff(StaffSaveStaff staffSaveStaff) {
		
		Integer staffId = staffSaveStaff.getStaffId();
		
		if(staffId == null) {
			staffSaveStaff.setStaffId(0);
		}
		
		return staffDAO.saveStaff(staffSaveStaff);
	}

	@Override
	@Transactional
	public StaffSaveStaffStatus saveStaffStatus(StaffSaveStaffStatus staffSaveStaffStatus) {
		
		Integer staffStatusId = staffSaveStaffStatus.getStaffStatusId();;
		
		if(staffStatusId == null) {
			staffSaveStaffStatus.setStaffStatusId(0);
		}
		
		return staffDAO.saveStaffStatus(staffSaveStaffStatus);
	}
}
