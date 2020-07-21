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
@Table(name = "InterceptGetInterceptIvoices")
public class InterceptGetInterceptInvoices {

	@Id
	@Column(name = "InterceptInvoiceID")
	private Integer interceptInvoiceId;
	
	@Column(name = "InvoiceNumber")
	private String invoiceNumber;
	
	@Column(name = "PaidDate")
	private Date paidDate;
	
	@Column(name = "PaidAmount")
	private Double paidAmount;
	
	@Column(name = "CheckNumber")
	private String checkNumber;
	
	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "UpdatedBy")
	private String updatedBy;
	
	@Column(name = "Updated")
	private Date updated;
	
	@Column(name = "ALSProvider")
	private String alsProvider;
	
	@Column(name = "InvoiceTotal")
	private Double invoiceTotal;

	public Integer getInterceptInvoiceId() {
		return interceptInvoiceId;
	}

	public void setInterceptInvoiceId(Integer interceptInvoiceId) {
		this.interceptInvoiceId = interceptInvoiceId;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getAlsProvider() {
		return alsProvider;
	}

	public void setAlsProvider(String alsProvider) {
		this.alsProvider = alsProvider;
	}

	public String getInvoiceTotal() {
		
		if(invoiceTotal != null) {
			NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
			String formatted = nf.format(invoiceTotal);
			
			return formatted;
		} else {
			return null;
		}
	}

	public void setInvoiceTotal(Double invoiceTotal) {
		this.invoiceTotal = invoiceTotal;
	}

	public String getPaidDate() {
		
		if(paidDate != null) {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy");
			String date = simpleDateFormat.format(paidDate);
			
			return date;
		} else {
			return null;
		}
	}

	public void setPaidDate(Date paidDate) {
		this.paidDate = paidDate;
	}

	public String getPaidAmount() {
		
		if(paidAmount != null) {
			NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
			String formatted = nf.format(paidAmount);
			
			return formatted;
		} else {
			return null;
		}
	}

	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}

	public String getCheckNumber() {
		return checkNumber;
	}

	public void setCheckNumber(String checkNumber) {
		this.checkNumber = checkNumber;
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
