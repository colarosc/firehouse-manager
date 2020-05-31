package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "EMSGetPCRs")
public class EMSGetPCRs {

	@Id
	@Column(name = "PCRID")
	private Integer pcrId;
	
	@Column(name = "ActivityID")
	private Integer activityId;
	
	@Column(name = "EMSClaimsID")
	private Integer emsClaimsId;
	
	@Column(name = "InterceptID")
	private Integer interceptId;
	
	@Column(name = "EMSIncidentNumber")
	private String emsIncidentNumber;
	
	@Column(name = "IncidentDate")
	private Date incidentDate;
	
	@Column(name = "PCRStatus")
	private String pcrStatus;
	
	@Column(name = "CompleteDate")
	private Date completeDate;
	
	@Column(name = "FirstName")
	private String firstName;
	
	@Column(name = "LastName")
	private String lastName;
	
	@Column(name = "PatientName")
	private String patientName;
	
	@Column(name = "DateOfBirth")
	private Date dateOfBirth;
	
	@Column(name = "Outcome")
	private String outcome;
	
	@Column(name = "Mileage")
	private String mileage;
	
	@Column(name = "ExternalSourceSystem")
	private String externalSourceSystem;
	
	@Column(name = "ExternalSourceID")
	private String externalSourceId;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "Updated")
	private Date updated;
	
	@Column(name = "ALS")
	private String als;

	public Integer getPcrId() {
		return pcrId;
	}

	public void setPcrId(Integer pcrId) {
		this.pcrId = pcrId;
	}
	
	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}
	
	public Integer getEmsClaimsId() {
		return emsClaimsId;
	}

	public void setEmsClaimsId(Integer emsClaimsId) {
		this.emsClaimsId = emsClaimsId;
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

	public String getIncidentDate() {
		
		return FormatValue.formatDate(incidentDate, 2);
	}

	public void setIncidentDate(Date incidentDate) {
		this.incidentDate = incidentDate;
	}

	public String getPcrStatus() {
		return pcrStatus;
	}

	public void setPcrStatus(String pcrStatus) {
		this.pcrStatus = pcrStatus;
	}

	public String getCompleteDate() {
		
		return FormatValue.formatDate(completeDate, 2);
	}

	public void setCompleteDate(Date completeDate) {
		this.completeDate = completeDate;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public Date getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getOutcome() {
		return outcome;
	}

	public void setOutcome(String outcome) {
		this.outcome = outcome;
	}

	public String getMileage() {
		return mileage;
	}

	public void setMileage(String mileage) {
		this.mileage = mileage;
	}

	public String getExternalSourceSystem() {
		return externalSourceSystem;
	}

	public void setExternalSourceSystem(String externalSourceSystem) {
		this.externalSourceSystem = externalSourceSystem;
	}

	public String getExternalSourceId() {
		return externalSourceId;
	}

	public void setExternalSourceId(String externalSourceId) {
		this.externalSourceId = externalSourceId;
	}

	public String getCreated() {
		
		return FormatValue.formatDate(created, 2);
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getUpdated() {
		
		return FormatValue.formatDate(updated, 2);
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}

	public String getAls() {
		return als;
	}

	public void setAls(String als) {
		this.als = als;
	}
}

