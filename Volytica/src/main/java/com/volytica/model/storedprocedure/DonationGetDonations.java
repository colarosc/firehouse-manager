package com.volytica.model.storedprocedure;

import java.text.NumberFormat;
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
	public int donationId;
	
	@Column(name = "CampaignYear")
	public int campaignYear;

	@Column(name = "DonorID")
	public int donorId;
	
	@Column(name = "CampaignID")
	public int campaignId;

	@Column(name = "PaymentType")
	public String paymentType;

	@Column(name = "CheckNumber")
	public String checkNumber;

	@Column(name = "Amount")
	public Double amount;
	
	@Column(name = "StartDate")
	public String startDate;
	
	@Column(name = "EndDate")
	public String endDate;

	@Column(name = "CreatedBy")
	public String createdBy;

	@Column(name = "Created")
	public String created;

	@Column(name = "UpdatedBy")
	public String updatedBy;

	@Column(name = "Updated")
	public String updated;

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
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String donationAmount = nf.format(amount);
		
		return donationAmount;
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
		return created;
	}

	public void setCreated(String created) {
		this.created = created;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getUpdated() {
		return updated;
	}

	public void setUpdated(String updated) {
		this.updated = updated;
	}
}
