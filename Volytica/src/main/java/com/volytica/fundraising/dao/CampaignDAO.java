package com.volytica.fundraising.dao;

import java.util.List;

import com.volytica.findraising.model.Campaign;

public interface CampaignDAO {

	public List<Campaign> getCampaigns();

	public Campaign getCampaign(int campaignId);

	public List<Campaign> getCampaignHistory();

	public void saveCampaign(Campaign campaign);

	public void deleteCampaign(Campaign campaign);
	
}
