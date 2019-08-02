package com.volytica.fundraising.service;

import java.util.List;

import com.volytica.model.storedprocedure.CampaignGetCampaigns;

public interface CampaignService {

		public List<CampaignGetCampaigns> getCampaigns(Integer campaignId);
		public void saveCampaign(CampaignGetCampaigns campaign);
		public void deleteCampaign(CampaignGetCampaigns campaign);

}
