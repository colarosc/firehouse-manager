package com.volytica.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.ems.dao.ClaimsDAO;
import com.volytica.ems.dao.PCRDAO;
import com.volytica.model.storedprocedure.EMSGetBilledPCRs;
import com.volytica.model.storedprocedure.EMSGetIncompletePCRs;
import com.volytica.model.storedprocedure.EMSGetMissingPCRs;
import com.volytica.model.storedprocedure.EMSGetPCRs;

@Service
public class PCRServiceImpl implements PCRService {
	
	@Autowired
	PCRDAO pcrDAO;
	
	@Autowired
	ClaimsDAO claimsDAO;

	@Override
	@Transactional
	public List<EMSGetPCRs> getPCRs(String pcrId) {
		
		return pcrDAO.getPCRs(pcrId);
	}

	@Override
	@Transactional
	public List<EMSGetMissingPCRs> getMissingPCRs() {
		
		return pcrDAO.getMissingPCRs();
	}

	@Override
	@Transactional
	public List<EMSGetIncompletePCRs> getIncompletePCRs() {
		
		return pcrDAO.getIncompletePCRs();
	}

	@Override
	@Transactional
	public List<EMSGetBilledPCRs> getBilledPCRs() {
		
		return pcrDAO.getBilledPCRs();
	}
}
