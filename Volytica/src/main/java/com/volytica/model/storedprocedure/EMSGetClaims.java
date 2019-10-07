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
	@Column(name = "PCRID")
	private String pcrId;
	
	@Column(name = "EMSIncidentNumber")
	private String emsIncidentNumber;

	@Column(name = "IncidentDate")
	private Date incidentDate;
	
	@Column(name = "SourceSystem")
	private String sourceSystem;

	@Column(name = "BillingCompanyID")
	private String billingCompanyId;

	@Column(name = "Insurance")
	private String insurance;

	@Column(name = "Payor")
	private String payor;

	@Column(name = "BillingCompanyStatus")
	private String billingCompanyStatus;

	@Column(name = "Unit")
	private String unit;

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

	public String getPcrid() {
		return pcrId;
	}

	public void setPcrid(String pcrId) {
		this.pcrId = pcrId;
	}

	public String getPcrId() {
		return pcrId;
	}

	public void setPcrId(String pcrId) {
		this.pcrId = pcrId;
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

	public String getSourceSystem() {
		return sourceSystem;
	}

	public void setSourceSystem(String sourceSystem) {
		this.sourceSystem = sourceSystem;
	}

	public String getBillingCompanyId() {
		return billingCompanyId;
	}

	public void setBillingCompanyId(String billingCompanyId) {
		this.billingCompanyId = billingCompanyId;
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

	public String getBillingCompanyStatus() {
		return billingCompanyStatus;
	}

	public void setBillingCompanyStatus(String billingCompanyStatus) {
		this.billingCompanyStatus = billingCompanyStatus;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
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