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
	@Column
	private String PCRID;
	
	@Column
	private String SourceSystem;
	
	@Column
	private String IncidentNumber;
	
	@Column
	private String IncidentDate;
	
	@Column
	private String PCRStatus;
	
	@Column
	private Date CompleteDate;
	
	@Column
	private String FirstName;
	
	@Column
	private String LastName;
	
	@Column
	private String DateOfBirth;
	
	@Column
	private String Outcome;
	
	@Column
	private String Mileage;
	
	@Column
	private Date Created;
	
	@Column
	private Date Updated;

	public String getPCRID() {
		return PCRID;
	}

	public void setPCRID(String pCRID) {
		PCRID = pCRID;
	}

	public String getSourceSystem() {
		return SourceSystem;
	}

	public void setSourceSystem(String sourceSystem) {
		SourceSystem = sourceSystem;
	}

	public String getIncidentNumber() {
		return IncidentNumber;
	}

	public void setIncidentNumber(String incidentNumber) {
		IncidentNumber = incidentNumber;
	}

	public String getIncidentDate() {
		return IncidentDate;
	}

	public void setIncidentDate(String incidentDate) {
		IncidentDate = incidentDate;
	}

	public String getPCRStatus() {
		return PCRStatus;
	}

	public void setPCRStatus(String pCRStatus) {
		PCRStatus = pCRStatus;
	}

	public Date getCompleteDate() {
		return CompleteDate;
	}

	public void setCompleteDate(Date completeDate) {
		CompleteDate = completeDate;
	}

	public String getFirstName() {
		return FirstName;
	}

	public void setFirstName(String firstName) {
		FirstName = firstName;
	}

	public String getLastName() {
		return LastName;
	}

	public void setLastName(String lastName) {
		LastName = lastName;
	}

	public String getDateOfBirth() {
		return DateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		DateOfBirth = dateOfBirth;
	}

	public String getOutcome() {
		return Outcome;
	}

	public void setOutcome(String outcome) {
		Outcome = outcome;
	}

	public String getMileage() {
		return Mileage;
	}

	public void setMileage(String mileage) {
		this.Mileage = mileage;
	}

	public Date getCreated() {
		return Created;
	}

	public void setCreated(Date created) {
		Created = created;
	}

	public Date getUpdated() {
		return Updated;
	}

	public void setUpdated(Date updated) {
		Updated = updated;
	}
}

