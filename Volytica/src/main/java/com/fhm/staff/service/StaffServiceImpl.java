package com.fhm.staff.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fhm.staff.dao.StaffDAO;
import com.volytica.model.storedprocedure.StaffGetStaff;
import com.volytica.model.storedprocedure.StaffGetStaffDetail;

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
}
