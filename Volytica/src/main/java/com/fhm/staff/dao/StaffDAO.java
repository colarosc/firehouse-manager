package com.fhm.staff.dao;

import java.util.List;

import com.volytica.model.storedprocedure.StaffGetStaff;
import com.volytica.model.storedprocedure.StaffGetStaffDetail;

public interface StaffDAO {
	public List<StaffGetStaff> getStaff(String status, int stationId);
	public StaffGetStaffDetail getStaffDetail(int staffId, int stationId);
}
