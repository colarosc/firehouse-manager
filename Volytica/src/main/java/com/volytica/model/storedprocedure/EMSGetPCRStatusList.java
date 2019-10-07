package com.volytica.model.storedprocedure;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GetEMSPCRStatusList")
public class EMSGetPCRStatusList {

	@Id
	@Column(name = "ActivityID")
	public String activityId;
	
	@Column(name = "EMSIncidentNumber")
	public String emsIncidentNumber;
	
	@Column(name = "ActivityDate")
	public Date activityDate;
	
	@Column(name = "IncidentLocation")
	public String incidentLocation;
	
	@Column(name = "ALS")
	public String als;
	
	@Column(name = "Outcome")
	public String outcome;
	
	@Column(name = "OfficerIncharge")
	public String officerIncharge;
	
	@Column(name = "PCRID")
	public String pcrid;
	
	@Column(name = "PCRStatus")
	public String pcrStatus;
	
	@Column(name = "BillingCompanyStatus")
	public String billingCompanyStatus;

	public String getActivityId() {
		return activityId;
	}

	public void setActivityId(String activityId) {
		this.activityId = activityId;
	}

	public String getEmsIncidentNumber() {
		return emsIncidentNumber;
	}

	public void setEmsIncidentNumber(String emsIncidentNumber) {
		this.emsIncidentNumber = emsIncidentNumber;
	}

	public String getActivityDate() {
		
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
		String date = simpleDateFormat.format(activityDate);
		
		return date;
	}

	public void setActivityDate(Date activityDate) {
		this.activityDate = activityDate;
	}

	public String getIncidentLocation() {
		return incidentLocation;
	}

	public void setIncidentLocation(String incidentLocation) {
		this.incidentLocation = incidentLocation;
	}

	public String getAls() {
		return als;
	}

	public void setAls(String als) {
		this.als = als;
	}

	public String getOutcome() {
		return outcome;
	}

	public void setOutcome(String outcome) {
		this.outcome = outcome;
	}

	public String getOfficerIncharge() {
		return officerIncharge;
	}

	public void setOfficerIncharge(String officerIncharge) {
		this.officerIncharge = officerIncharge;
	}

	public String getPcrid() {
		return pcrid;
	}

	public void setPcrid(String pcrid) {
		this.pcrid = pcrid;
	}

	public String getPcrStatus() {
		return pcrStatus;
	}

	public void setPcrStatus(String pcrStatus) {
		this.pcrStatus = pcrStatus;
	}

	public String getBillingCompanyStatus() {
		return billingCompanyStatus;
	}

	public void setBillingCompanyStatus(String billingCompanyStatus) {
		this.billingCompanyStatus = billingCompanyStatus;
	}
}
