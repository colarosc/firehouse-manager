package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMSGetIncompletePCRs")
public class EMSGetIncompletePCRs {

	@Id
	@Column(name ="IncidentNumber")
	private String incidentNumber;
	
	@Column(name ="IncidentDate")
	private Date incidentDate;
	
	@Column(name ="IncidentLocation")
	private String incidentLocation;
	
	@Column(name ="Outcome")
	private String outcome;
	
	@Column(name = "OfficerInCharge")
	private String officerInCharge;
	
	@Column(name ="PCRID")
	private String pcrid;
	
	@Column(name ="PCRStatus")
	private String pcrStatus;

	public String getIncidentNumber() {
		return incidentNumber;
	}

	public void setIncidentNumber(String incidentNumber) {
		this.incidentNumber = incidentNumber;
	}

	public Date getIncidentDate() {
		return incidentDate;
	}

	public void setIncidentDate(Date incidentDate) {
		this.incidentDate = incidentDate;
	}

	public String getIncidentLocation() {
		return incidentLocation;
	}

	public void setIncidentLocation(String incidentLocation) {
		this.incidentLocation = incidentLocation;
	}

	public String getOutcome() {
		return outcome;
	}

	public void setOutcome(String outcome) {
		this.outcome = outcome;
	}

	public String getOfficerInCharge() {
		return officerInCharge;
	}

	public void setOfficerInCharge(String officerInCharge) {
		this.officerInCharge = officerInCharge;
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
}
