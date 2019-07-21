package com.volytica.fundraising.model;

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
	
	@Column(name = "Mailings")
	private int mailings;

	public int getCampaignId() {
		return campaignId;
	}

	public void setCampaignId(int campaignId) {
		this.campaignId = campaignId;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getDonors() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formattedCampaignTotal = nf.format(amount);
		
		return formattedCampaignTotal;
	}

	public void setDonors(int donors) {
		this.donors = donors;
	}

	public int getMailings() {
		return mailings;
	}

	public void setMailings(int mailings) {
		this.mailings = mailings;
	}
}
