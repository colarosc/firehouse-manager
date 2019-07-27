package com.volytica.fundraising.service;

import java.util.List;

import com.volytica.model.storedprocedure.Campaign;
import com.volytica.model.storedprocedure.CurrentCampaign;

public interface CampaignService {

		public List<Campaign> getCampaigns();
		public Campaign getCampaign(int campaignId);
		public List<Campaign> getCampaignHistory();
		public Campaign getCurrentCampaign(int campaignId);
		public void saveCampaign(Campaign campaign);
		public void deleteCampaign(Campaign campaign);
		public CurrentCampaign getCampaignDetail(int campaignId);

}
