package com.volytica.ems.dao;

import java.util.List;

import com.volytica.model.storedprocedure.EMSGetActivity;
import com.volytica.model.storedprocedure.EMSGetDashboardTotals;

public interface EMSDAO {
	public EMSGetDashboardTotals getDashboardTotals();
	public List<EMSGetActivity> getActivity(int activityId);
}
