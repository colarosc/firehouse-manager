package com.volytica.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.EMSGetClaims;
import com.volytica.model.storedprocedure.EMSGetClaimsTransactions;

@Service
public interface ClaimsService {
	public List<EMSGetClaims> getClaims(Integer emsClaimsId, String externalPcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName);
	public List<EMSGetClaimsTransactions> getClaimsTransactions(Integer pcrId, Integer stationId);
}
