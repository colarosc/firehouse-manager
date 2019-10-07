package com.volytica.ems.service;

import java.util.List;

import com.volytica.model.storedprocedure.EMSGetDashboardTotals;

public interface EMSService {
	public List<EMSGetDashboardTotals> getDashboardTotals();
}
