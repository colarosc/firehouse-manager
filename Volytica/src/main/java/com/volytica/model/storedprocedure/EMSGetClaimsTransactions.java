package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "EMSGetClaimsTransactions")
public class EMSGetClaimsTransactions {

	@Id
	@Column(name = "EMSClaimsTransactionID")
	private Integer emsClaimsTransactionId;
	
	@Column(name = "PCRID")
	private Integer pcrId;
	
	@Column(name = "PostedDate")
	private Date postedDate;
	
	@Column(name = "Payment")
	private Double payment;

	public Integer getEmsClaimsTransactionId() {
		return emsClaimsTransactionId;
	}

	public void setEmsClaimsTransactionId(Integer emsClaimsTransactionId) {
		this.emsClaimsTransactionId = emsClaimsTransactionId;
	}

	public Integer getPcrId() {
		return pcrId;
	}

	public void setPcrId(Integer pcrId) {
		this.pcrId = pcrId;
	}

	public String getPostedDate() {
		return FormatValue.formatDate(postedDate, 1);
	}

	public void setPostedDate(Date postedDate) {
		this.postedDate = postedDate;
	}

	public String getPayment() {
		return FormatValue.formatCurrency(payment, 1);
	}

	public void setPayment(Double payment) {
		this.payment = payment;
	}
}
