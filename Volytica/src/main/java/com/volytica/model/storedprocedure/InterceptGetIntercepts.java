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
@Table(name = "EMSGetIntercepts")
public class InterceptGetIntercepts {

	@Id
	@Column(name = "InterceptID")
	private Integer interceptId;
	
	@Column(name = "PCRID")
	private Integer pcrId;
	
	@Column(name = "EMSClaimsID")
	private Integer emsClaimsId;
	
	@Column(name = "ActivityID")
	private Integer activityId;
	
	@Column(name = "ALSProvider")
	private String alsProvider;

	@Column(name = "InterceptDate")
	private Date interceptDate;

	@Column(name = "PatientName")
	private String patientName;

	@Column(name = "Charge")
	private Double charge;

	@Column(name = "PaymentOverride")
	private Integer paymentOverride;

	@Column(name = "ExternalSourceSystem")
	private String externalSourceSystem;

	@Column(name = "ExternalSourceID")
	private String externalSourceID;
	
	@Column(name = "EMSIncidentNumber")
	private String emsIncidentNumber;
	
	@Column(name = "ExternalPCRID")
	private String externalPcrId;
	
	@Column(name = "ClaimsPayment")
	private Double claimsPayment;
	
	@Column(name = "IsPaid")
	private Integer isPaid;
	
	@Column(name = "InvoiceNumber")
	private String invoiceNumber;
	
	@Column(name = "PaidDate")
	private Date paidDate;
	
	@Column(name = "Payment")
	private Double payment;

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

	public Integer getEmsClaimsId() {
		return emsClaimsId;
	}

	public void setEmsClaimsId(Integer emsClaimsId) {
		this.emsClaimsId = emsClaimsId;
	}

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public String getAlsProvider() {
		return alsProvider;
	}

	public void setAlsProvider(String alsProvider) {
		this.alsProvider = alsProvider;
	}

	public String getInterceptDate() {
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd-yyyy");
			String date = simpleDateFormat.format(interceptDate);
			
			return date;
		} catch (Exception e) {
			return "";
		}
	}

	public void setInterceptDate(Date interceptDate) {
		this.interceptDate = interceptDate;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getCharge() {
		try {
			NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
			String formatted = nf.format(charge);
			
			return formatted;
		} catch (Exception e) {
			return "";
		}
	}

	public void setCharge(Double charge) {
		this.charge = charge;
	}

	public Integer getPaymentOverride() {
		return paymentOverride;
	}

	public void setPaymentOverride(Integer paymentOverride) {
		this.paymentOverride = paymentOverride;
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

	public String getExternalPcrId() {
		return externalPcrId;
	}

	public void setExternalPcrId(String externalPcrId) {
		this.externalPcrId = externalPcrId;
	}

	public String getClaimsPayment() {
		try {
			NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
			String formatted = nf.format(claimsPayment);
		
			return formatted;
		} catch (Exception e) {
			return "";
		}
	}

	public void setClaimsPayment(Double claimsPayment) {
		this.claimsPayment = claimsPayment;
	}
	
	public void setIsPaid(Integer isPaid) {
		this.isPaid = isPaid;
	}

	public Integer getIsPaid() {
		return isPaid;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getPaidDate() {
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd-yyyy");
			String date = simpleDateFormat.format(paidDate);
			
			return date;
		
		} catch(Exception e) {
			return "";
		}
	}

	public void setPaidDate(Date paidDate) {
		this.paidDate = paidDate;
	}

	public String getPayment() {
		try {
			NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
			String formatted = nf.format(payment);
			
			return formatted;
		} catch (Exception e) {
			return "";
		}
	}

	public void setPayment(Double payment) {
		this.payment = payment;
	}
}
