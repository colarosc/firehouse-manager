package com.volytica.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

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
public interface InterceptService {
	public List<InterceptGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName);
	public List<InterceptGetListByStatus> getInterceptStatusList(String status);
	public List<InterceptGetActivityByDate> getActivityByDate(String interceptDate);
	public void saveIntercept(InterceptGetIntercepts intercept);
	public IntercepDeleteIntercept deleteIntercept(IntercepDeleteIntercept intercept);
	public InterceptAssignPCRtoIntercept assignPCRtoIntercept(InterceptAssignPCRtoIntercept intercept);
	public InterceptUnassignPCRFromIntercept unassignPCRFromIntercept(InterceptUnassignPCRFromIntercept intercept);
	public void processInterceptPayment();
	public void approvePaymentOverride(int interceptId);
	public InterceptAutoApproveInterceptPayment autoApprovePayments();
	public InterceptProcessApproved processApprovedIntercepts();
	public List<InterceptGetInterceptInvoices> getInterceptInvoices(Integer interceptInvoiceId);
	public List<InterceptGetInterceptPayments> getInterceptPayments(Integer invoicePaymentId, Integer interceptInvoiceId);
	public InterceptSaveInterceptInvoice saveInterceptInvoice(InterceptSaveInterceptInvoice interceptInvoice);
	public List<InterceptGetInterceptImportProviders> getInterceptImportProviders(int stationId);
	public InterceptSaveInterceptImportSettings saveInterceptImportSettings(InterceptSaveInterceptImportSettings settings);
	public InterceptDeleteInterceptImportSettings deleteInterceptImportSettings(int interceptImportSettingsId, int stationId);
}
