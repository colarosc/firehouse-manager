package com.volytica.fundraising.dao;

import java.util.List;

import com.volytica.entities.Campaign;
import com.volytica.fundraising.model.CurrentCampaign;

public interface CampaignDAO {

	public List<Campaign> getCampaigns();

	public Campaign getCampaign(int campaignId);

	public List<Campaign> getCampaignHistory();

	public void saveCampaign(Campaign campaign);

	public void deleteCampaign(Campaign campaign);

	public CurrentCampaign getCampaginDetail(int campaignId);
	
}
