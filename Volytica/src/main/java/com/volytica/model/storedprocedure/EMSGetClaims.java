package com.volytica.model.storedprocedure;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMSGetClaims")
public class EMSGetClaims {
	
	@Id
	@Column(name = "EMSClaimsID")
	private Integer emsClaimsId;
	
	@Column(name = "PCRID")
	private Integer pcrId;
	
	@Column(name = "ActivityID")
	private Integer activityId;
	
	@Column(name = "InterceptID")
	private Integer interceptId;
	
	@Column(name = "ExternalPCRID")
	private String externalPcrId;
	
	@Column(name = "EMSIncidentNumber")
	private String emsIncidentNumber;

	@Column(name = "IncidentDate")
	private Date incidentDate;
	
	@Column(name = "PatientName")
	private String patientName;
	
	@Column(name = "ExternalSourceSystem")
	private String externalSourceSystem;
	
	@Column(name = "ExternalSourceID")
	private String externalSourceId;

	@Column(name = "Insurance")
	private String insurance;

	@Column(name = "Payor")
	private String payor;

	@Column(name = "ClaimsStatus")
	private String claimsStatus;

	@Column(name = "BillingLevel")
	private String billingLevel;

	@Column(name = "GrossCharge")
	private Double grossCharge;

	@Column(name = "ContractualAllowance")
	private Double contractualAllowance;

	@Column(name = "NetCharge")
	private Double netCharge;

	@Column(name = "RevenueAdjustment")
	private Double revenueAdjustment;

	@Column(name = "Payment")
	private Double payment;

	@Column(name = "WriteOff")
	private Double writeOff;

	@Column(name = "Refund")
	private Double refund;

	@Column(name = "Balance")
	private Double balance;

	@Column(name = "Created")
	private Date created;

	@Column(name = "Updated")
	private Date updated;

	public Integer getEmsClaimsId() {
		return emsClaimsId;
	}

	public void setEmsClaimsId(Integer emsClaimsId) {
		this.emsClaimsId = emsClaimsId;
	}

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
	
	public Integer getInterceptId() {
		return interceptId;
	}

	public void setInterceptId(Integer interceptId) {
		this.interceptId = interceptId;
	}

	public String getExternalPcrId() {
		return externalPcrId;
	}

	public void setExternalPcrId(String pcrId) {
		this.externalPcrId = pcrId;
	}

	public String getEmsIncidentNumber() {
		return emsIncidentNumber;
	}

	public void setEmsIncidentNumber(String emsIncidentNumber) {
		this.emsIncidentNumber = emsIncidentNumber;
	}
	
	public String getIncidentDate() {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
		String date = simpleDateFormat.format(incidentDate);
		
		return date;
	}

	public void setIncidentDate(Date incidentDate) {
		this.incidentDate = incidentDate;
	}
	
	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.externalSourceSystem = patientName;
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

	public String getInsurance() {
		return insurance;
	}

	public void setInsurance(String insurance) {
		this.insurance = insurance;
	}

	public String getPayor() {
		return payor;
	}

	public void setPayor(String payor) {
		this.payor = payor;
	}

	public String getClaimsStatus() {
		return claimsStatus;
	}

	public void setClaimsStatus(String claimsStatus) {
		this.claimsStatus = claimsStatus;
	}

	public String getBillingLevel() {
		return billingLevel;
	}

	public void setBillingLevel(String billingLevel) {
		this.billingLevel = billingLevel;
	}

	public String getGrossCharge() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formatted = nf.format(grossCharge);
		
		return formatted;
	}

	public void setGrossCharge(Double grossCharge) {
		this.grossCharge = grossCharge;
	}

	public String getContractualAllowance() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formatted = nf.format(contractualAllowance);
		
		return formatted;
	}

	public void setContractualAllowance(Double contractualAllowance) {
		this.contractualAllowance = contractualAllowance;
	}

	public String getNetCharge() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formatted = nf.format(netCharge);
		
		return formatted;
	}

	public void setNetCharge(Double netCharge) {
		this.netCharge = netCharge;
	}

	public String getRevenueAdjustment() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formatted = nf.format(revenueAdjustment);
		
		return formatted;
	}

	public void setRevenueAdjustment(Double revenueAdjustment) {
		this.revenueAdjustment = revenueAdjustment;
	}

	public String getPayment() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formatted = nf.format(payment);
		
		return formatted;
	}

	public void setPayment(Double payment) {
		this.payment = payment;
	}

	public String getWriteOff() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formatted = nf.format(writeOff);
		
		return formatted;
	}

	public void setWriteOff(Double writeOff) {
		this.writeOff = writeOff;
	}

	public String getRefund() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formatted = nf.format(refund);
		
		return formatted;
	}

	public void setRefund(Double refund) {
		this.refund = refund;
	}

	public String getBalance() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formatted = nf.format(balance);
		
		return formatted;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public String getCreated() {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
		String date = simpleDateFormat.format(created);
		
		return date;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getUpdated() {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
		String date = simpleDateFormat.format(updated);
		
		return date;
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}
}