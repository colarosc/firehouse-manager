package com.volytica.model.storedprocedure;

import java.text.NumberFormat;
import java.util.Locale;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMSGetIntercepts")
public class EMSGetIntercepts {

	@Id
	@Column(name = "InterceptID")
	private Integer interceptId;
	
	@Column(name = "PCRID")
	private Integer pcrId;
	
	@Column(name = "ALSProvider")
	private String alsProvider;

	@Column(name = "InterceptDate")
	private String interceptDate;

	@Column(name = "PatientName")
	private String patientName;

	@Column(name = "Charge")
	private Double charge;

	@Column(name = "Balance")
	private Double balance;

	@Column(name = "ExternalSourceSystem")
	private String externalSourceSystem;

	@Column(name = "ExternalSourceID")
	private String externalSourceID;
	
	@Column(name = "EMSIncidentNumber")
	private String emsIncidentNumber;

	public Integer getInterceptId() {
		return interceptId;
	}

	public void setInterceptId(Integer interceptId) {
		this.interceptId = interceptId;
	}

	public Integer getPcrId() {
		return pcrId;
	}

	public void setPcrId(Integer pcrId) {
		this.pcrId = pcrId;
	}

	public String getAlsProvider() {
		return alsProvider;
	}

	public void setAlsProvider(String alsProvider) {
		this.alsProvider = alsProvider;
	}

	public String getInterceptDate() {
		return interceptDate;
	}

	public void setInterceptDate(String interceptDate) {
		this.interceptDate = interceptDate;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getCharge() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formatted = nf.format(charge);
		
		return formatted;
	}

	public void setCharge(Double charge) {
		this.charge = charge;
	}

	public String getBalance() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formatted = nf.format(balance);
		
		return formatted;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public String getExternalSourceSystem() {
		return externalSourceSystem;
	}

	public void setExternalSourceSystem(String externalSourceSystem) {
		this.externalSourceSystem = externalSourceSystem;
	}

	public String getExternalSourceID() {
		return externalSourceID;
	}

	public void setExternalSourceID(String externalSourceID) {
		this.externalSourceID = externalSourceID;
	}

	public String getEmsIncidentNumber() {
		return emsIncidentNumber;
	}

	public void setEmsIncidentNumber(String emsIncidentNumber) {
		this.emsIncidentNumber = emsIncidentNumber;
	}
}
