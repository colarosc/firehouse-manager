package com.fhm.staff.service;

import java.util.List;

import com.volytica.model.storedprocedure.StaffGetStaff;
import com.volytica.model.storedprocedure.StaffGetStaffDetail;
import com.volytica.model.storedprocedure.StaffGetStatus;
import com.volytica.model.storedprocedure.StaffGetStatusDetail;
import com.volytica.model.storedprocedure.StaffSaveStaff;
import com.volytica.model.storedprocedure.StaffSaveStaffStatus;

public interface StaffService {
	public List<StaffGetStaff> getStaff(String status, int stationId);
	public StaffGetStaffDetail getStaffDetail(int staffId, int stationId);
	public List<StaffGetStatus> getStaffStatus(int staffId, int stationId);
	public StaffGetStatusDetail getStaffStatusDetail(int staffStatusId, int stationId);
	public StaffSaveStaff saveStaff(StaffSaveStaff staffSaveStaff);
	public StaffSaveStaffStatus saveStaffStatus(StaffSaveStaffStatus staffSaveStaffStatus);
}
