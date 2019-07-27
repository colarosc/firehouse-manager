package com.volytica.model.storedprocedure;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;

@Entity
@Table(name = "Donation")
@SqlResultSetMapping(
		name = "Donations",
		classes = {
				@ConstructorResult(
						targetClass = Donation.class,
						columns = {
								@ColumnResult(name = "DonationID"),
								@ColumnResult(name = "CampaignID")
								
						}
				)
		}
	)
public class Donation {
	
	@Id
	@Column(name = "DonationID")
	public int donationId;
	
	@Column(name = "CampaignID")
	public int campaignId;

	@Column(name = "CampaignYear")
	public String campaignYear;

	@Column(name = "PaymentType")
	public String paymentType;

	@Column(name = "CheckNumber")
	public String checkNumber;

	@Column(name = "Amount")
	public String amount;

	@Column(name = "CreatedBy")
	public String createdBy;

	@Column(name = "Created")
	public String created;

	@Column(name = "UpdatedBy")
	public String updatedBy;

	@Column(name = "Updated")
	public String updated;

	@Column(name = "TotalDonation")
	public String totalDonation;

	@Column(name = "AverageDonation")
	public String averageDonation;

	public Donation() {
		
	}

	public int getDonationId() {
		return donationId;
	}

	public void setDonationId(int donationId) {
		this.donationId = donationId;
	}

	public int getCampaignId() {
		return campaignId;
	}

	public void setCampaignId(int campaignId) {
		this.campaignId = campaignId;
	}

	public String getCampaignYear() {
		return campaignYear;
	}

	public void setCampaignYear(String campaignYear) {
		this.campaignYear = campaignYear;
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
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getCreatedby() {
		return createdBy;
	}

	public void setCreatedby(String createdby) {
		this.createdBy = createdby;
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

	public String getTotalDonation() {
		return totalDonation;
	}

	public void setTotalDonation(String totalDonation) {
		this.totalDonation = totalDonation;
	}

	public String getAverageDonation() {
		return averageDonation;
	}

	public void setAverageDonation(String averageDonation) {
		this.averageDonation = averageDonation;
	}
	
}
