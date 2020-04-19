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
@Table(name = "DonationGetDonations")
public class DonationGetDonations {

	@Id
	@Column(name = "DonationID")
	private int donationId;
	
	@Column(name = "CampaignYear")
	private int campaignYear;

	@Column(name = "DonorID")
	private int donorId;
	
	@Column(name = "DisplayName")
	private String displayName;

	@Column(name = "CampaignID")
	private int campaignId;

	@Column(name = "PaymentType")
	private String paymentType;

	@Column(name = "CheckNumber")
	private String checkNumber;

	@Column(name = "Amount")
	private Double amount;
	
	@Column(name = "StartDate")
	private String startDate;
	
	@Column(name = "endDate")
	private String endDate;

	@Column(name = "CreatedBy")
	private String createdBy;

	@Column(name = "Created")
	private Date created;

	@Column(name = "UpdatedBy")
	private String updatedBy;

	@Column(name = "Updated")
	private Date updated;

	public int getDonationId() {
		return donationId;
	}

	public void setDonationId(int donationId) {
		this.donationId = donationId;
	}

	public int getCampaignYear() {
		return campaignYear;
	}

	public void setCampaignYear(int campaignYear) {
		this.campaignYear = campaignYear;
	}
	
	public int getDonorId() {
		return donorId;
	}

	public void setDonorId(int donorId) {
		this.donorId = donorId;
	}

	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public int getCampaignId() {
		return campaignId;
	}

	public void setCampaignId(int campaignId) {
		this.campaignId = campaignId;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public String getCheckNumber() {
		return checkNumber;
	}

	public void setCheckNumber(String checkNumber) {
		this.checkNumber = checkNumber;
	}

	public String getAmount() {
		
		try {
			NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
			String donationAmount = nf.format(amount);
			
			return donationAmount;
		} catch (Exception e) {
			return null;
		}
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreated() {
		
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
			String date = simpleDateFormat.format(created);
			
			return date;
		} catch(Exception e) {
			return null;
		}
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
		
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
			String date = simpleDateFormat.format(updated);
			
			return date;
		} catch(Exception e) {
			return null;
		}
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}
}
