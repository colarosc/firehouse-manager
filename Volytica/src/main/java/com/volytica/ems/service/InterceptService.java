package com.volytica.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.EMSGetIntercepts;

@Service
public interface InterceptService {
	public List<EMSGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName);
}
