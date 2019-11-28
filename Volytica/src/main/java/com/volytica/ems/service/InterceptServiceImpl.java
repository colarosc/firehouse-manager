package com.volytica.ems.service;

import java.util.List;

import org.omg.CORBA.PRIVATE_MEMBER;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.ems.dao.InterceptDAO;
import com.volytica.model.storedprocedure.InterceptGetIntercepts;
import com.volytica.model.storedprocedure.InterceptGetActivityByDate;
import com.volytica.model.storedprocedure.InterceptGetListByStatus;

@Service
public class InterceptServiceImpl implements InterceptService {

	@Autowired
	InterceptDAO interceptDAO;
	
	@Override
	@Transactional
	public List<InterceptGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		return interceptDAO.getIntercepts(interceptId, pcrId, emsIncidentNumber, externalSourceId, startDate, endDate, firstName, lastName);
	}

	@Override
	@Transactional
	public List<InterceptGetListByStatus> getInterceptStatusList(String status) {
		
		return interceptDAO.getInterceptStatusList(status);
	}
	
	@Override
	@Transactional
	public List<InterceptGetActivityByDate> getActivityByDate(String interceptDate) {
		
		return interceptDAO.getActivityByDate(interceptDate);
	}

	@Override
	@Transactional
	public void saveIntercept(InterceptGetIntercepts intercept) {
		
		interceptDAO.saveIntercept(intercept);
	}
	
	@Override
	@Transactional
	public void deleteIntercept(InterceptGetIntercepts intercept) {
		
		interceptDAO.deleteIntercept(intercept);
	}
	
	@Override
	@Transactional
	public void assignPCRtoIntercept(InterceptGetIntercepts intercept) {
		
		interceptDAO.assignPCRtoIntercept(intercept);
	}
	
	@Override
	@Transactional
	public void unassignPCRFromIntercept(InterceptGetIntercepts intercept) {
		
		interceptDAO.unassignPCRFromIntercept(intercept);
	}
	
	@Override
	@Transactional
	public void processInterceptPayment() {
		
		interceptDAO.processInterceptPayment();
	}

	@Override
	@Transactional
	public void approvePaymentOverride(int interceptId) {
		
		interceptDAO.approvePaymentOverride(interceptId);
	}
}
