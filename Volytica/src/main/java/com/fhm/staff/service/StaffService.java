package com.fhm.staff.service;

import java.util.List;

import com.volytica.model.storedprocedure.StaffGetStaff;
import com.volytica.model.storedprocedure.StaffGetStaffDetail;

public interface StaffService {
	public List<StaffGetStaff> getStaff(String status, int stationId);
	public StaffGetStaffDetail getStaffDetail(int staffId, int stationId);
}
