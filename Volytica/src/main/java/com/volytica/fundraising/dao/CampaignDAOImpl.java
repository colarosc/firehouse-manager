package com.volytica.fundraising.dao;

import java.util.List;

import javax.persistence.NoResultException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.Campaign;
import com.volytica.model.storedprocedure.CurrentCampaign;

@Repository
public class CampaignDAOImpl implements CampaignDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<Campaign> getCampaigns() {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Campaign> query = currentSession.createNativeQuery("EXEC usp_Campaign_GetCampaigns",Campaign.class);
		
		List<Campaign> campaignList = query.getResultList();
		
		return campaignList;
		
	}

	@Override
	public Campaign getCampaign(int campaignId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Campaign> query = currentSession.createNativeQuery("EXEC usp_Campaign_GetCampaign :campaignId",Campaign.class);
		query.setParameter("campaignId", campaignId);
		
		try {
			Campaign campaignDetail = query.getSingleResult();
			return campaignDetail;
		}
		catch(NoResultException ex) {
			return null;
		}
		
	}

	@Override
	public List<Campaign> getCampaignHistory() {
		
		//Session currentSession = sessionFactory.getCurrentSession();
		
		//Query<Campaign> query = currentSession.createNativeQuery("EXEC usp_");
		//List<Campaign> campaignHistory = query.getResultList();
		
		return null;
	}

	@Override
	public void saveCampaign(Campaign campaign) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Campaign> query = currentSession.createNativeQuery("EXEC usp_Campaign_SaveCampaign :campaignId, :campaignYear, :campaignDescription, :campaignStatus, :createdBy",Campaign.class);
		query.setParameter("campaignId", campaign.getCampaignId());
		query.setParameter("campaignYear", campaign.getCampaignYear());
		query.setParameter("campaignDescription", campaign.getCampaignDescription());
		query.setParameter("campaignStatus", campaign.getCampaignStatus());
		query.setParameter("createdBy", campaign.getCreatedBy());
		query.executeUpdate();
	}

	@Override
	public void deleteCampaign(Campaign campaign) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Campaign> query = currentSession.createNativeQuery("EXEC usp_Campaign_DeleteCampaign :campaignId", Campaign.class);
		query.setParameter("campaignId", campaign.getCampaignId()).executeUpdate();
	}

	@Override
	public CurrentCampaign getCampaginDetail(int campaignId) {
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<CurrentCampaign> query = currentSession.createNativeQuery("EXEC usp_Campaign_GetCurrentCampaign :campaignId", CurrentCampaign.class);
		query.setParameter("campaignId", campaignId);
		
		try {
			CurrentCampaign currentCampaign = query.getSingleResult();
			return currentCampaign;
		}
		catch(NoResultException ex) {
			return null;
		}
	}
	
}
