package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMSGetPCRs")
public class EMSGetPCRs {

	@Id
	@Column(name = "PCRID")
	private String pcrId;
	
	@Column(name = "SourceSystem")
	private String sourceSystem;
	
	@Column(name = "IncidentNumber")
	private String incidentNumber;
	
	@Column(name = "IncidentDate")
	private String incidentDate;
	
	@Column(name = "PCRStatus")
	private String pcrStatus;
	
	@Column(name = "CompleteDate")
	private Date completeDate;
	
	@Column(name = "PatientName")
	private String patientName;
	
	@Column(name = "DateOfBirth")
	private String dateOfBirth;
	
	@Column(name = "Outcome")
	private String outcome;
	
	@Column(name = "Mileage")
	private String mileage;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "Updated")
	private Date updated;

	public String getPcrId() {
		return pcrId;
	}

	public void setPcrId(String pcrId) {
		this.pcrId = pcrId;
	}

	public String getSourceSystem() {
		return sourceSystem;
	}

	public void setSourceSystem(String sourceSystem) {
		this.sourceSystem = sourceSystem;
	}

	public String getIncidentNumber() {
		return incidentNumber;
	}

	public void setIncidentNumber(String incidentNumber) {
		this.incidentNumber = incidentNumber;
	}

	public String getIncidentDate() {
		return incidentDate;
	}

	public void setIncidentDate(String incidentDate) {
		this.incidentDate = incidentDate;
	}

	public String getPcrStatus() {
		return pcrStatus;
	}

	public void setPcrStatus(String pcrStatus) {
		this.pcrStatus = pcrStatus;
	}

	public Date getCompleteDate() {
		return completeDate;
	}

	public void setCompleteDate(Date completeDate) {
		this.completeDate = completeDate;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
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

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public Date getUpdated() {
		return updated;
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}
}

