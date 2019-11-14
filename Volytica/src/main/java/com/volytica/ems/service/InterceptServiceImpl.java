package com.volytica.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.ems.dao.InterceptDAO;
import com.volytica.model.storedprocedure.EMSGetIntercepts;

@Service
public class InterceptServiceImpl implements InterceptService {

	@Autowired
	InterceptDAO interceptDAO;
	
	@Override
	@Transactional
	public List<EMSGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		return interceptDAO.getIntercepts(interceptId, pcrId, emsIncidentNumber, externalSourceId, startDate, endDate, firstName, lastName);
	}

}
