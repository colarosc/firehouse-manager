package com.volytica.ems.dao;

import java.util.List;

import com.volytica.model.storedprocedure.EMSGetIntercepts;

public interface InterceptDAO {
	
	public List<EMSGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName);
}
