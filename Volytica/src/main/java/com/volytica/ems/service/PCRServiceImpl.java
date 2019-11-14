package com.volytica.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.ems.dao.ClaimsDAO;
import com.volytica.ems.dao.PCRDAO;
import com.volytica.model.storedprocedure.EMSGetPCRStatusList;
import com.volytica.model.storedprocedure.EMSGetPCRs;

@Service
public class PCRServiceImpl implements PCRService {
	
	@Autowired
	PCRDAO pcrDAO;
	
	@Autowired
	ClaimsDAO claimsDAO;

	@Override
	@Transactional
	public List<EMSGetPCRs> getPCRs(Integer pcrId, String externalSourceId, String emsIncidentNumber, String startDate, String endDate, String firstName, String lastName) {
		
		return pcrDAO.getPCRs(pcrId, externalSourceId, emsIncidentNumber, startDate, endDate, firstName, lastName);
	}

	@Override
	@Transactional
	public List<EMSGetPCRStatusList> getPCRStatusList(String status) {
		
		return pcrDAO.getPCRStatusList(status);
	}
}
