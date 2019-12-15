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
@Table(name = "InterceptGetInterceptPayments")
public class InterceptGetInterceptPayments {
	
	@Id
	@Column(name = "InterceptPaymentID")
	private Integer interceptPaymentId;
	
	@Column(name = "InterceptInvoiceID")
	private Integer interceptInvoiceID;
	
	@Column(name = "InterceptID")
	private Integer interceptId;
	
	@Column(name = "Payment")
	private Double payment;
	
	@Column(name = "ALSProvider")
	private String alsProvider;
	
	@Column(name = "PatientName")
	private String patientName;
	
	@Column(name = "InterceptDate")
	private Date interceptDate;
	
	@Column(name = "ExternalSourceSystem")
	private String externalSourceSystem;
	
	@Column(name = "ExternalSourceID")
	private String externalSourceId;
	
	@Column(name = "PCRID")
	private String pcrId;
	
	@Column(name = "ExternalPCRSystem")
	private String externalPcrSystem;
	
	@Column(name = "ExternalPCRID")
	private String externalPcrId;
	
	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "UpdatedBy")
	private String updatedBy;
	
	@Column(name = "Updated")
	private Date updated;

	public Integer getInterceptPaymentId() {
		return interceptPaymentId;
	}

	public void setInterceptPaymentId(Integer interceptPaymentId) {
		this.interceptPaymentId = interceptPaymentId;
	}

	public Integer getInterceptInvoiceID() {
		return interceptInvoiceID;
	}

	public void setInterceptInvoiceID(Integer interceptInvoiceID) {
		this.interceptInvoiceID = interceptInvoiceID;
	}

	public Integer getInterceptId() {
		return interceptId;
	}

	public void setInterceptId(Integer interceptId) {
		this.interceptId = interceptId;
	}

	public String getPayment() {
		
		if(payment != null) {
			NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
			String formatted = nf.format(payment);
			
			return formatted;
		} else {
			return null;
		}
	}

	public void setPayment(Double payment) {
		this.payment = payment;
	}

	public String getAlsProvider() {
		return alsProvider;
	}

	public void setAlsProvider(String alsProvider) {
		this.alsProvider = alsProvider;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getInterceptDate() {
		
		if(interceptDate != null) {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy");
			String date = simpleDateFormat.format(interceptDate);
			
			return date;
		} else {
			return null;
		}
	}

	public void setInterceptDate(Date interceptDate) {
		this.interceptDate = interceptDate;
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

	public String getPcrId() {
		return pcrId;
	}

	public void setPcrId(String pcrId) {
		this.pcrId = pcrId;
	}

	public String getExternalPcrSystem() {
		return externalPcrSystem;
	}

	public void setExternalPcrSystem(String externalPcrSystem) {
		this.externalPcrSystem = externalPcrSystem;
	}

	public String getExternalPcrId() {
		return externalPcrId;
	}

	public void setExternalPcrId(String externalPcrId) {
		this.externalPcrId = externalPcrId;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreated() {
		
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
		String date = simpleDateFormat.format(created);
		
		return date;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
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
