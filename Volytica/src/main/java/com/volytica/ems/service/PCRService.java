package com.volytica.ems.service;

import java.util.List;

import com.volytica.model.storedprocedure.EMSGetBilledPCRs;
import com.volytica.model.storedprocedure.EMSGetIncompletePCRs;
import com.volytica.model.storedprocedure.EMSGetMissingPCRs;
import com.volytica.model.storedprocedure.EMSGetPCRs;

public interface PCRService {
	public List<EMSGetPCRs> getPCRs(String pcrId);
	public List<EMSGetMissingPCRs> getMissingPCRs();
	public List<EMSGetIncompletePCRs> getIncompletePCRs();
	public List<EMSGetBilledPCRs> getBilledPCRs();
}
