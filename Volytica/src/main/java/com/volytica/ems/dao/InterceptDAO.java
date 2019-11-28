package com.volytica.ems.dao;

import java.util.List;

import com.volytica.model.storedprocedure.InterceptGetIntercepts;
import com.volytica.model.storedprocedure.InterceptGetActivityByDate;
import com.volytica.model.storedprocedure.InterceptGetListByStatus;

public interface InterceptDAO {
	
	public List<InterceptGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName);
	public List<InterceptGetListByStatus> getInterceptStatusList(String status);
	public List<InterceptGetActivityByDate> getActivityByDate(String interceptDate);
	public void saveIntercept(InterceptGetIntercepts intercept);
	public void deleteIntercept(InterceptGetIntercepts intercept);
	public void assignPCRtoIntercept(InterceptGetIntercepts intercept);
	public void unassignPCRFromIntercept(InterceptGetIntercepts intercept);
	public void processInterceptPayment();
	public void approvePaymentOverride(int interceptId);
}
