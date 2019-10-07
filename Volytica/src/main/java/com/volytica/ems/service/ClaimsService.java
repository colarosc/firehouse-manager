package com.volytica.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.EMSGetClaims;
import com.volytica.model.storedprocedure.EMSGetDashboardTotals;

@Service
public interface ClaimsService {
	
	public List<EMSGetClaims> getClaims(String pcrId, String incidentNumber, String billingCompanyId, String startDate, String endDate);
}
