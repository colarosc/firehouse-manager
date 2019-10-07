package com.volytica.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.ems.dao.ClaimsDAO;
import com.volytica.model.storedprocedure.EMSGetClaims;
import com.volytica.model.storedprocedure.EMSGetDashboardTotals;

@Service
public class ClaimsServiceImpl implements ClaimsService {
	
	@Autowired
	ClaimsDAO claimsDAO;

	@Override
	@Transactional
	public List<EMSGetClaims> getClaims(String pcrId, String incidentNumber, String billingCompanyId, String startDate, String endDate) {
		
		return claimsDAO.getClaims(pcrId, incidentNumber, billingCompanyId, startDate, endDate);
	}
}
