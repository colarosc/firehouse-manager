package com.volytica.model.storedprocedure;

import java.text.NumberFormat;
import java.util.Locale;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "CurrentCampaign")
public class CurrentCampaign {
	
	@Id
	@Column(name = "CampaignID")
	private int campaignId;

	@Column(name = "Amount")
	private Double amount;
	
	@Column(name = "Donors")
	private int donors;

	public int getCampaignId() {
		return campaignId;
	}

	public void setCampaignId(int campaignId) {
		this.campaignId = campaignId;
	}

	public String getAmount() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formattedCampaignTotal = nf.format(amount);
		
		return formattedCampaignTotal;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public int getDonors() {
		return donors;
	}

	public void setDonors(int donors) {
		this.donors = donors;
	}

}
