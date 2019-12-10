package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "InterceptGetInterceptIvoices")
public class InterceptGetInterceptIvoices {

	@Id
	@Column(name = "InterceptInvoiceID")
	private Integer interceptInvoiceId;
	
	@Column(name = "InvoiceNumber")
	private String invoiceNumber;
	
	@Column(name = "ALSProvider")
	private String alsProvider;
	
	@Column(name = "PaidDate")
	private Date pasidDate;
	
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

	public Date getPasidDate() {
		return pasidDate;
	}

	public void setPasidDate(Date pasidDate) {
		this.pasidDate = pasidDate;
	}

	public Double getPaidAmount() {
		return paidAmount;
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

	public Date getCreated() {
		return created;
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

	public Date getUpdated() {
		return updated;
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}
}
