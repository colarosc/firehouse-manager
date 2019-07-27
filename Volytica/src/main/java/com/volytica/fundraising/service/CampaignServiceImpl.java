package com.volytica.fundraising.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.fundraising.dao.CampaignDAO;
import com.volytica.model.storedprocedure.Campaign;
import com.volytica.model.storedprocedure.CurrentCampaign;

@Service
public class CampaignServiceImpl implements CampaignService {

	@Autowired
	private CampaignDAO campaignDAO;
	
	@Override
	@Transactional
	public List<Campaign> getCampaigns() {
		
		return campaignDAO.getCampaigns();
		
	}

	@Override
	@Transactional
	public Campaign getCampaign(int campaignId) {
		
		return campaignDAO.getCampaign(campaignId);
	}

	@Override
	@Transactional
	public List<Campaign> getCampaignHistory() {
		
		return campaignDAO.getCampaignHistory();
	}

	@Override
	@Transactional
	public Campaign getCurrentCampaign(int campaignId) {
		
		return null;
	}

	@Override
	@Transactional
	public void saveCampaign(Campaign campaign) {
		
		campaignDAO.saveCampaign(campaign);
	}

	@Override
	@Transactional
	public void deleteCampaign(Campaign campaign) {
		
		campaignDAO.deleteCampaign(campaign);
	}

	@Override
	@Transactional
	public CurrentCampaign getCampaignDetail(int campaignId) {
		
		return campaignDAO.getCampaginDetail(campaignId);
	}
	
}
