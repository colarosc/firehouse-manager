package com.volytica.ems.service;

import java.util.List;

import com.volytica.model.storedprocedure.EMSGetActivity;
import com.volytica.model.storedprocedure.EMSGetDashboardTotals;

public interface EMSService {
	public EMSGetDashboardTotals getDashboardTotals();
	public List<EMSGetActivity> getActivity(int activityId);
}
