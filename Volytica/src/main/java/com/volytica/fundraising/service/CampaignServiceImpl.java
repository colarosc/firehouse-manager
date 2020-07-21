package com.volytica.fundraising.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.fundraising.dao.CampaignDAO;
import com.volytica.model.storedprocedure.CampaignGetCampaigns;

@Service
public class CampaignServiceImpl implements CampaignService {

	@Autowired
	private CampaignDAO campaignDAO;
	
	@Override
	@Transactional
	public List<CampaignGetCampaigns> getCampaigns(Integer campaignId, String campaignStatus) {
		
		return campaignDAO.getCampaigns(campaignId, campaignStatus);
		
	}

	@Override
	@Transactional
	public void saveCampaign(CampaignGetCampaigns campaign) {
		
		campaignDAO.saveCampaign(campaign);
	}

	@Override
	@Transactional
	public void deleteCampaign(CampaignGetCampaigns campaign) {
		
		campaignDAO.deleteCampaign(campaign);
	}

}
