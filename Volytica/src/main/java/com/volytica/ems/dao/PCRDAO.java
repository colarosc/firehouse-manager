package com.volytica.ems.dao;

import java.util.List;

import com.volytica.model.storedprocedure.EMSGetPCRStatusList;
import com.volytica.model.storedprocedure.EMSGetPCRs;

public interface PCRDAO {
	
	public List<EMSGetPCRs> getPCRs(Integer pcrId, String externalSourceId, String emsIncidentNumber, String startDate, String endDate, String firstName, String lastName);
	public List<EMSGetPCRStatusList> getPCRStatusList(String status);
}
