package com.volytica.fundraising.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.MailingGetMailingList;

@Repository
public class MailingDAOImpl implements MailingDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<MailingGetMailingList> getMailingList(String mailingType, Integer campaignId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<MailingGetMailingList> query = currentSession.createNativeQuery("EXEC usp_Mailing_GetMailingList :CampaignID, :MailingType", MailingGetMailingList.class);
		query.setParameter("CampaignID", campaignId);
		query.setParameter("MailingType", mailingType);
		
		List<MailingGetMailingList> result = query.getResultList();
		
		return result;
	}
}
