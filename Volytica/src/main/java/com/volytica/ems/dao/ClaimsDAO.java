package com.volytica.ems.dao;

import java.util.List;

import com.volytica.model.storedprocedure.EMSGetClaims;
import com.volytica.model.storedprocedure.EMSGetClaimsTransactions;

public interface ClaimsDAO {

		public List<EMSGetClaims> getClaims(Integer emsClaimsId, String externalPcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName);
		public List<EMSGetClaimsTransactions> getClaimsTransactions(Integer pcrId, Integer stationId);
}
