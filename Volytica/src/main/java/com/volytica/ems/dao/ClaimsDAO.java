package com.volytica.ems.dao;

import java.util.List;

import com.volytica.model.storedprocedure.EMSGetClaims;

public interface ClaimsDAO {

		public List<EMSGetClaims> getClaims(String pcrId, String incidentNumber, String billingCompanyId, String startDate, String endDate);
}
