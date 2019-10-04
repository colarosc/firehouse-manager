package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMSGetClaims")
public class EMSGetClaims {
	
	@Id
	@Column
	private String PCRID;
	
	@Column
	private String IncidentNumber;

	@Column
	private String SourceSystem;

	@Column
	private String BillingCompanyID;

	@Column
	private String Insurance;

	@Column
	private String Payor;

	@Column
	private String BillingCompanyStatus;

	@Column
	private String Unit;

	@Column
	private String GrossCharge;

	@Column
	private String ContractualAllowance;

	@Column
	private String NetCharge;

	@Column
	private String RevenueAdjustment;

	@Column
	private String Payment;

	@Column
	private String WriteOff;

	@Column
	private String Refund;

	@Column
	private String Balance;

	@Column
	private String BillingLevel;

	@Column
	private String BillingCharge;

	@Column
	private String InterceptCharge;

	@Column
	private String OtherCharge;

	@Column
	private String NetRevenue;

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

	public String getIncidentNumber() {
		return IncidentNumber;
	}

	public void setIncidentNumber(String incidentNumber) {
		IncidentNumber = incidentNumber;
	}

	public String getSourceSystem() {
		return SourceSystem;
	}

	public void setSourceSystem(String sourceSystem) {
		SourceSystem = sourceSystem;
	}

	public String getBillingCompanyID() {
		return BillingCompanyID;
	}

	public void setBillingCompanyID(String billingCompanyID) {
		BillingCompanyID = billingCompanyID;
	}

	public String getInsurance() {
		return Insurance;
	}

	public void setInsurance(String insurance) {
		Insurance = insurance;
	}

	public String getPayor() {
		return Payor;
	}

	public void setPayor(String payor) {
		Payor = payor;
	}

	public String getBillingCompanyStatus() {
		return BillingCompanyStatus;
	}

	public void setBillingCompanyStatus(String billingCompanyStatus) {
		BillingCompanyStatus = billingCompanyStatus;
	}

	public String getUnit() {
		return Unit;
	}

	public void setUnit(String unit) {
		Unit = unit;
	}

	public String getGrossCharge() {
		return GrossCharge;
	}

	public void setGrossCharge(String grossCharge) {
		GrossCharge = grossCharge;
	}

	public String getContractualAllowance() {
		return ContractualAllowance;
	}

	public void setContractualAllowance(String contractualAllowance) {
		ContractualAllowance = contractualAllowance;
	}

	public String getNetCharge() {
		return NetCharge;
	}

	public void setNetCharge(String netCharge) {
		NetCharge = netCharge;
	}

	public String getRevenueAdjustment() {
		return RevenueAdjustment;
	}

	public void setRevenueAdjustment(String revenueAdjustment) {
		RevenueAdjustment = revenueAdjustment;
	}

	public String getPayment() {
		return Payment;
	}

	public void setPayment(String payment) {
		Payment = payment;
	}

	public String getWriteOff() {
		return WriteOff;
	}

	public void setWriteOff(String writeOff) {
		WriteOff = writeOff;
	}

	public String getRefund() {
		return Refund;
	}

	public void setRefund(String refund) {
		Refund = refund;
	}

	public String getBalance() {
		return Balance;
	}

	public void setBalance(String balance) {
		Balance = balance;
	}

	public String getBillingLevel() {
		return BillingLevel;
	}

	public void setBillingLevel(String billingLevel) {
		BillingLevel = billingLevel;
	}

	public String getBillingCharge() {
		return BillingCharge;
	}

	public void setBillingCharge(String billingCharge) {
		BillingCharge = billingCharge;
	}

	public String getInterceptCharge() {
		return InterceptCharge;
	}

	public void setInterceptCharge(String interceptCharge) {
		InterceptCharge = interceptCharge;
	}

	public String getOtherCharge() {
		return OtherCharge;
	}

	public void setOtherCharge(String otherCharge) {
		OtherCharge = otherCharge;
	}

	public String getNetRevenue() {
		return NetRevenue;
	}

	public void setNetRevenue(String netRevenue) {
		NetRevenue = netRevenue;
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