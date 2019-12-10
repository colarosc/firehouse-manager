package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@Entity
@Table(name = "CampaignGetCampaigns")
public class CampaignGetCampaigns {
	
	@Id
	@Column(name = "CampaignID")
	private int campaignId;
	
	@Column(name = "CampaignYear")
	private String campaignYear;
	
	@Column(name = "CampaignDescription")
	private String campaignDescription;
	
	@Column(name = "CampaignStatus")
	private String campaignStatus;
	
	@Column(name = "CampaignTotal")
	private Double campaignTotal;
	
	@Column(name = "TotalDonors")
	private int totalDonors;
	
	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "UpdatedBy")
	private String updatedBy;
	
	@Column(name = "Updated")
	private Date updated;
	
	public CampaignGetCampaigns() {
		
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

	public String getCampaignDescription() {
		return campaignDescription;
	}

	public void setCampaignDescription(String campaignDescription) {
		this.campaignDescription = campaignDescription;
	}

	public String getCampaignStatus() {
		return campaignStatus;
	}

	public void setCampaignStatus(String campaignStatus) {
		this.campaignStatus = campaignStatus;
	}

	public int getTotalDonors() {
		return totalDonors;
	}

	public void setTotalDonors(int totalDonors) {
		this.totalDonors = totalDonors;
	}

	public void setCampaignTotal(Double campaignTotal) {
		this.campaignTotal = campaignTotal;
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

	public String getCampaignTotal() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
		String formattedCampaignTotal = nf.format(campaignTotal);
		
		return formattedCampaignTotal;
	}
	
}
;
