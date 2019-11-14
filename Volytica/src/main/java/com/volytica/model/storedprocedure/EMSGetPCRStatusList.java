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
	public Integer activityId;
	
	@Column(name = "InterceptID")
	public Integer interceptId;
	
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
	public Integer pcrid;
	
	@Column(name = "ExternalSourceID")
	public String externalSourceId;
	
	@Column(name = "PCRStatus")
	public String pcrStatus;
	
	@Column(name = "EMSClaimsID")
	public Integer emsClaimsId;
	
	@Column(name = "ClaimsStatus")
	public String claimsStatus;

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public Integer getInterceptId() {
		return interceptId;
	}

	public void setInterceptId(Integer interceptId) {
		this.interceptId = interceptId;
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

	public Integer getPcrid() {
		return pcrid;
	}

	public void setPcrid(Integer pcrid) {
		this.pcrid = pcrid;
	}

	public String getPcrStatus() {
		return pcrStatus;
	}

	public void setPcrStatus(String pcrStatus) {
		this.pcrStatus = pcrStatus;
	}

	public String getExternalSourceId() {
		return externalSourceId;
	}

	public void setExternalSourceId(String externalSourceId) {
		this.externalSourceId = externalSourceId;
	}

	public Integer getEmsClaimsId() {
		return emsClaimsId;
	}

	public void setEmsClaimsId(Integer emsClaimsId) {
		this.emsClaimsId = emsClaimsId;
	}

	public String getClaimsStatus() {
		return claimsStatus;
	}

	public void setClaimsStatus(String claimsStatus) {
		this.claimsStatus = claimsStatus;
	}
}
