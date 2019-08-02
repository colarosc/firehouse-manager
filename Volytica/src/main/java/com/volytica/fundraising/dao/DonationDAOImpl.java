package com.volytica.fundraising.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.DonationGetDonations;

@Repository
public class DonationDAOImpl implements DonationDAO {
	
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public List<DonationGetDonations> getDonations(String startDate, String endDate, Integer campaignId, Integer donorId, Integer donationId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<DonationGetDonations> query = currentSession.createNativeQuery("EXEC usp_Donation_GetDonations :startDate, :endDate, :campaignId, :donorId, :donationId", DonationGetDonations.class);
		query.setParameter("startDate", null);
		query.setParameter("endDate", null);
		query.setParameter("campaignId", campaignId);
		query.setParameter("donorId", donorId);
		query.setParameter("donationId", donationId);
		
		List<DonationGetDonations> donationList = query.getResultList();
		
		return donationList;
	}

}
