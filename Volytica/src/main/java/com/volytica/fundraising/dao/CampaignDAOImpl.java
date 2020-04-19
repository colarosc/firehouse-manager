package com.volytica.fundraising.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.CampaignGetCampaigns;

@Repository
public class CampaignDAOImpl implements CampaignDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<CampaignGetCampaigns> getCampaigns(Integer campaignId, String campaignStatus) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<CampaignGetCampaigns> query = currentSession.createNativeQuery("EXEC usp_Campaign_GetCampaigns :campaignId, :campaignStatus", CampaignGetCampaigns.class);
		query.setParameter("campaignId", campaignId);
		query.setParameter("campaignStatus", campaignStatus);
		
		List<CampaignGetCampaigns> campaignList = query.getResultList();
		
		return campaignList;
		
	}
/*
	@Override
	public CampaignGetCampaigns getCampaign(int campaignId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<CampaignGetCampaigns> query = currentSession.createNativeQuery("EXEC usp_Campaign_GetCampaign :campaignId",CampaignGetCampaigns.class);
		query.setParameter("campaignId", campaignId);
		
		try {
			CampaignGetCampaigns campaignDetail = query.getSingleResult();
			return campaignDetail;
		}
		catch(NoResultException ex) {
			return null;
		}
		
	}
*/
	@Override
	public void saveCampaign(CampaignGetCampaigns campaign) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<CampaignGetCampaigns> query = currentSession.createNativeQuery("EXEC usp_Campaign_SaveCampaign :campaignId, :campaignYear, :campaignDescription, :campaignStatus, :createdBy",CampaignGetCampaigns.class);
		query.setParameter("campaignId", campaign.getCampaignId());
		query.setParameter("campaignYear", campaign.getCampaignYear());
		query.setParameter("campaignDescription", campaign.getCampaignDescription());
		query.setParameter("campaignStatus", campaign.getCampaignStatus());
		query.setParameter("createdBy", campaign.getCreatedBy());
		query.executeUpdate();
	}

	@Override
	public void deleteCampaign(CampaignGetCampaigns campaign) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<CampaignGetCampaigns> query = currentSession.createNativeQuery("EXEC usp_Campaign_DeleteCampaign :campaignId", CampaignGetCampaigns.class);
		query.setParameter("campaignId", campaign.getCampaignId()).executeUpdate();
	}

}
