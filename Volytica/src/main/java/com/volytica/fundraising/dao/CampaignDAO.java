package com.volytica.fundraising.dao;

import java.util.List;

import com.volytica.model.storedprocedure.Campaign;
import com.volytica.model.storedprocedure.CurrentCampaign;

public interface CampaignDAO {

	public List<Campaign> getCampaigns();

	public Campaign getCampaign(int campaignId);

	public List<Campaign> getCampaignHistory();

	public void saveCampaign(Campaign campaign);

	public void deleteCampaign(Campaign campaign);

	public CurrentCampaign getCampaginDetail(int campaignId);
	
}
