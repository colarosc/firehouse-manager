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
@Table(name = "InterceptSaveInterceptInvoice")
public class InterceptSaveInterceptInvoice {

	@Id
	@Column(name = "InterceptInvoiceID")
	private Integer interceptInvoiceId;

	@Column(name = "PaidDate")
	private Date paidDate;

	@Column(name = "PaidAmount")
	private Double paidAmount;

	@Column(name = "CheckNumber")
	private String checkNumber;
	
	@Column(name = "ReturnCode")
	private String returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;

	public Integer getInterceptInvoiceId() {
		return interceptInvoiceId;
	}

	public void setInterceptInvoiceId(Integer interceptInvoiceId) {
		this.interceptInvoiceId = interceptInvoiceId;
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

	public String getReturnCode() {
		return returnCode;
	}

	public void setReturnCode(String returnCode) {
		this.returnCode = returnCode;
	}

	public String getReturnMessage() {
		return returnMessage;
	}

	public void setReturnMessage(String returnMessage) {
		this.returnMessage = returnMessage;
	}
	
}
