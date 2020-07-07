package com.volytica.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.ems.dao.ClaimsDAO;
import com.volytica.model.storedprocedure.EMSGetClaims;
import com.volytica.model.storedprocedure.EMSGetClaimsTransactions;

@Service
public class ClaimsServiceImpl implements ClaimsService {
	
	@Autowired
	ClaimsDAO claimsDAO;

	@Override
	@Transactional
	public List<EMSGetClaims> getClaims(Integer emsClaimsId, String externalPcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		return claimsDAO.getClaims(emsClaimsId, externalPcrId, emsIncidentNumber, externalSourceId, startDate, endDate, firstName, lastName);
	}
	
	@Override
	@Transactional
	public List<EMSGetClaimsTransactions> getClaimsTransactions(Integer pcrId, Integer stationId) {
		
		return claimsDAO.getClaimsTransactions(pcrId, stationId);
	}
}
