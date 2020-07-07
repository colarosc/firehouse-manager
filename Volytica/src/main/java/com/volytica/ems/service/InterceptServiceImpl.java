package com.volytica.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.ems.dao.InterceptDAO;
import com.volytica.model.storedprocedure.IntercepDeleteIntercept;
import com.volytica.model.storedprocedure.InterceptAssignPCRtoIntercept;
import com.volytica.model.storedprocedure.InterceptAutoApproveInterceptPayment;
import com.volytica.model.storedprocedure.InterceptDeleteInterceptImportSettings;
import com.volytica.model.storedprocedure.InterceptGetActivityByDate;
import com.volytica.model.storedprocedure.InterceptGetInterceptImportProviders;
import com.volytica.model.storedprocedure.InterceptGetInterceptInvoices;
import com.volytica.model.storedprocedure.InterceptGetInterceptPayments;
import com.volytica.model.storedprocedure.InterceptGetIntercepts;
import com.volytica.model.storedprocedure.InterceptGetListByStatus;
import com.volytica.model.storedprocedure.InterceptProcessApproved;
import com.volytica.model.storedprocedure.InterceptSaveInterceptImportSettings;
import com.volytica.model.storedprocedure.InterceptSaveInterceptInvoice;
import com.volytica.model.storedprocedure.InterceptUnassignPCRFromIntercept;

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
	public IntercepDeleteIntercept deleteIntercept(IntercepDeleteIntercept intercept) {
		
		return interceptDAO.deleteIntercept(intercept);
	}
	
	@Override
	@Transactional
	public InterceptAssignPCRtoIntercept assignPCRtoIntercept(InterceptAssignPCRtoIntercept intercept) {
		
		return interceptDAO.assignPCRtoIntercept(intercept);
	}
	
	@Override
	@Transactional
	public InterceptUnassignPCRFromIntercept unassignPCRFromIntercept(InterceptUnassignPCRFromIntercept intercept) {
		
		return interceptDAO.unassignPCRFromIntercept(intercept);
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

	@Override
	@Transactional
	public InterceptAutoApproveInterceptPayment autoApprovePayments() {
		
		return interceptDAO.autoApprovePayments();
	}
	
	@Override
	@Transactional
	public InterceptProcessApproved processApprovedIntercepts() {
		
		return interceptDAO.processApprovedIntercepts();
	}

	@Override
	@Transactional
	public List<InterceptGetInterceptInvoices> getInterceptInvoices(Integer interceptInvoiceId) {
		
		return interceptDAO.getInterceptInvoices(interceptInvoiceId);
	}

	@Override
	@Transactional
	public List<InterceptGetInterceptPayments> getInterceptPayments(Integer interceptPaymentId, Integer interceptInvoiceId) {
		
		return interceptDAO.getInterceptPayments(interceptPaymentId, interceptInvoiceId);
	}

	@Override
	@Transactional
	public InterceptSaveInterceptInvoice saveInterceptInvoice(InterceptSaveInterceptInvoice interceptInvoice) {
		
		return interceptDAO.saveInterceptInvoice(interceptInvoice);
	}

	@Override
	@Transactional
	public List<InterceptGetInterceptImportProviders> getInterceptImportProviders(int stationId) {

		return interceptDAO.getInterceptImportProviders(stationId);
	}

	@Override
	@Transactional
	public InterceptSaveInterceptImportSettings saveInterceptImportSettings(InterceptSaveInterceptImportSettings settings) {
		
		return interceptDAO.saveInterceptImportSettings(settings);
	}

	@Override
	@Transactional
	public InterceptDeleteInterceptImportSettings deleteInterceptImportSettings(int interceptImportSettingsId, int stationId) {
		
		return interceptDAO.deleteInterceptImportSettings(interceptImportSettingsId, stationId);
	}
}