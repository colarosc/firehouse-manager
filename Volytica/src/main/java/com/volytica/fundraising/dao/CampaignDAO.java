package com.volytica.fundraising.dao;

import java.util.List;

import com.volytica.model.storedprocedure.CampaignGetCampaigns;

public interface CampaignDAO {

	public List<CampaignGetCampaigns> getCampaigns(Integer campaignId);
	public void saveCampaign(CampaignGetCampaigns campaign);
	public void deleteCampaign(CampaignGetCampaigns campaign);

}
