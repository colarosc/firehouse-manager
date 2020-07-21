package com.volytica.ems.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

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

@Repository
public class InterceptDAOImpl implements InterceptDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<InterceptGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetIntercepts> query = currentSession.createNativeQuery("EXEC usp_Intercept_GetIntercepts :InterceptID, :PCRID, :EMSIncidentNumber, :ExternalSourceID, :StartDate, :EndDate, :FirstName, :LastName", InterceptGetIntercepts.class);
		query.setParameter("InterceptID", interceptId);
		query.setParameter("PCRID", pcrId);
		query.setParameter("EMSIncidentNumber", emsIncidentNumber);
		query.setParameter("ExternalSourceID", externalSourceId);
		query.setParameter("StartDate", startDate);
		query.setParameter("EndDate", endDate);
		query.setParameter("FirstName", firstName);
		query.setParameter("LastName", lastName);
		
		List<InterceptGetIntercepts> interceptList = query.getResultList();
		
		return interceptList;
	}

	@Override
	public List<InterceptGetListByStatus> getInterceptStatusList(String status) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetListByStatus> query = currentSession.createNativeQuery("EXEC usp_Intercept_GetListByStatus :Status", InterceptGetListByStatus.class);
		query.setParameter("Status", status);
		
		List<InterceptGetListByStatus> interceptList = query.getResultList();
		
		return interceptList;
	}

	@Override
	public List<InterceptGetActivityByDate> getActivityByDate(String interceptDate) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetActivityByDate> query = currentSession.createNativeQuery("EXEC usp_Intercept_GetActivityByDate :IncidentDate", InterceptGetActivityByDate.class);
		query.setParameter("IncidentDate", interceptDate);
		
		List<InterceptGetActivityByDate> activityList = query.getResultList();
		
		return activityList;
	}
	
	@Override
	public void saveIntercept(InterceptGetIntercepts intercept) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetIntercepts> query = currentSession.createNativeQuery("EXEC usp_Intercept_SaveIntercept :InterceptID, :PCRID", InterceptGetIntercepts.class);
		query.setParameter("InterceptID", intercept.getInterceptId());
		query.setParameter("PCRID", intercept.getPcrId());
		query.executeUpdate();
	}
	
	@Override
	public IntercepDeleteIntercept deleteIntercept(IntercepDeleteIntercept intercept) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<IntercepDeleteIntercept> query = currentSession.createNativeQuery("EXEC usp_Intercept_DeleteIntercept :InterceptID", IntercepDeleteIntercept.class);
		query.setParameter("InterceptID", intercept.getInterceptId());
		
		IntercepDeleteIntercept result = query.getSingleResult();
		
		return result;
	}
	
	@Override
	public InterceptAssignPCRtoIntercept assignPCRtoIntercept(InterceptAssignPCRtoIntercept intercept) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptAssignPCRtoIntercept> query = currentSession.createNativeQuery("EXEC usp_Intercept_AssignPCRtoIntercept :InterceptID, :PCRID", InterceptAssignPCRtoIntercept.class);
		query.setParameter("InterceptID", intercept.getInterceptId());
		query.setParameter("PCRID", intercept.getPcrId());
		
		InterceptAssignPCRtoIntercept result = query.getSingleResult();
		
		return  result;
	}

	@Override
	public InterceptUnassignPCRFromIntercept unassignPCRFromIntercept(InterceptUnassignPCRFromIntercept intercept) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptUnassignPCRFromIntercept> query = currentSession.createNativeQuery("EXEC usp_Intercept_UnassignPCRFromIntercept :InterceptID", InterceptUnassignPCRFromIntercept.class);
		query.setParameter("InterceptID", intercept.getInterceptId());
		
		InterceptUnassignPCRFromIntercept result = query.getSingleResult();
		
		return  result;
	}

	@Override
	public void processInterceptPayment() {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query query = currentSession.createNativeQuery("EXEC usp_Intercept_ProcessApproved");
		query.executeUpdate();
	}
	
	@Override
	public void approvePaymentOverride(int interceptId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query query = currentSession.createNativeQuery("EXEC usp_Intercept_SetPaymentOverride :InterceptID");
		query.setParameter("InterceptID", interceptId);
		query.executeUpdate();
	}
	
	@Override
	public InterceptAutoApproveInterceptPayment autoApprovePayments() {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptAutoApproveInterceptPayment> query = currentSession.createNativeQuery("EXEC usp_Intercept_AutoApproveInterceptPayment", InterceptAutoApproveInterceptPayment.class);
		
		InterceptAutoApproveInterceptPayment result = query.getSingleResult();
		
		return result;
	}
	
	@Override
	public InterceptProcessApproved processApprovedIntercepts() {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptProcessApproved> query = currentSession.createNativeQuery("EXEC usp_Intercept_ProcessApproved", InterceptProcessApproved.class);
		
		InterceptProcessApproved result = query.getSingleResult();
		
		return result;
	}

	@Override
	public List<InterceptGetInterceptInvoices> getInterceptInvoices(Integer interceptInvoiceId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetInterceptInvoices> query = currentSession.createNativeQuery("EXEC usp_Intercept_GetInterceptInvoices :InterceptInvoiceID", InterceptGetInterceptInvoices.class);
		query.setParameter("InterceptInvoiceID", interceptInvoiceId);
		
		List<InterceptGetInterceptInvoices> result = query.getResultList();
		
		return result;
	}

	@Override
	public List<InterceptGetInterceptPayments> getInterceptPayments(Integer interceptPaymentId, Integer interceptInvoiceId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetInterceptPayments> query = currentSession.createNativeQuery("EXEC usp_Intercept_GetInterceptPayments :InterceptPaymentID, :InterceptInvoiceID", InterceptGetInterceptPayments.class);
		query.setParameter("InterceptPaymentID", interceptPaymentId);
		query.setParameter("InterceptInvoiceID", interceptInvoiceId);
		
		List<InterceptGetInterceptPayments> result = query.getResultList();
		
		return result;
	}
	
	@Override
	public InterceptSaveInterceptInvoice saveInterceptInvoice(InterceptSaveInterceptInvoice interceptInvoice) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptSaveInterceptInvoice> query = currentSession.createNativeQuery("EXEC usp_Intercept_SaveInterceptInvoice :InterceptInvoiceID, :PaidDate, :PaidAmount, :CheckNumber", InterceptSaveInterceptInvoice.class);
		query.setParameter("InterceptInvoiceID", interceptInvoice.getInterceptInvoiceId());
		query.setParameter("PaidDate", interceptInvoice.getPaidDate());
		query.setParameter("PaidAmount", interceptInvoice.getPaidAmount());
		query.setParameter("CheckNumber", interceptInvoice.getCheckNumber());
		
		try {
			InterceptSaveInterceptInvoice result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public List<InterceptGetInterceptImportProviders> getInterceptImportProviders(int stationId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptGetInterceptImportProviders> query = currentSession.createNativeQuery("EXEC usp_Intercept_GetInterceptImportProviders :StationID", InterceptGetInterceptImportProviders.class);
		query.setParameter("StationID", stationId);
		
		List<InterceptGetInterceptImportProviders> result = query.getResultList();
		
		return result;
	}
	
	@Override
	public InterceptSaveInterceptImportSettings saveInterceptImportSettings(InterceptSaveInterceptImportSettings settings) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptSaveInterceptImportSettings> query = currentSession.createNativeQuery("EXEC usp_Intercept_SaveInterceptImportSettings :InterceptImportSettingsID, :ALSProvider, :ExternalSourceSystem, :IgnoreBlankRows, :HeaderRowsToSkip, :FooterRowsToSkip, :InterceptDateIndex, :PatientNameIndex, :ChargeIndex, :ExternalSourceIDIndex, :StationID", InterceptSaveInterceptImportSettings.class);
		query.setParameter("InterceptImportSettingsID", settings.getInterceptImportSettingsId());
		query.setParameter("ALSProvider", settings.getAlsProvider());
		query.setParameter("ExternalSourceSystem", settings.getExternalSourceSystem());
		query.setParameter("IgnoreBlankRows", settings.getIgnoreBlankRows());
		query.setParameter("HeaderRowsToSkip", settings.getHeaderRowsToSkip());
		query.setParameter("FooterRowsToSkip", settings.getFooterRowsToSkip());
		query.setParameter("InterceptDateIndex", settings.getInterceptDateIndex());
		query.setParameter("PatientNameIndex", settings.getPatientNameIndex());
		query.setParameter("ChargeIndex", settings.getChargeIndex());
		query.setParameter("ExternalSourceIDIndex", settings.getExternalSourceIdIndex());
		query.setParameter("StationID", settings.getStationId());
		
		try {
			InterceptSaveInterceptImportSettings result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}
	
	@Override
	public InterceptDeleteInterceptImportSettings deleteInterceptImportSettings(int interceptImportSettingsId, int stationId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<InterceptDeleteInterceptImportSettings> query = currentSession.createNativeQuery("EXEC usp_Intercept_DeleteInterceptImportSettings :InterceptImportSettingsID, :StationID", InterceptDeleteInterceptImportSettings.class);
		query.setParameter("InterceptImportSettingsID", interceptImportSettingsId);
		query.setParameter("StationID", stationId);
		
		try {
			InterceptDeleteInterceptImportSettings result = query.getSingleResult();
			return result;
		} catch (Exception e) {
			return null;
		}
	}
}
