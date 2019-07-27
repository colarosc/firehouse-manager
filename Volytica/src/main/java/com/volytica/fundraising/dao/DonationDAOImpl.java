package com.volytica.fundraising.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.Donation;
import com.volytica.model.storedprocedure.DonationList;

@Repository
public class DonationDAOImpl implements DonationDAO {
	
	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<Donation> getDonationHistory(int donorId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Donation> query = currentSession.createNativeQuery("EXEC usp_Donor_GetDonationHistory :donorId", Donation.class);
		query.setParameter("donorId", donorId);
		
		List<Donation> donationList = query.getResultList();
		
		return donationList;
	}

	@Override
	public List<DonationList> getDonations(String startDate, String endDate, int campaignId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<DonationList> query = currentSession.createNativeQuery("EXEC usp_Donation_GetDonations :startDate, :endDate, :campaignId", "Donations");
		query.setParameter("startDate", startDate);
		query.setParameter("endDate", endDate);
		query.setParameter("campaignId", campaignId);
		
		List<DonationList> donationList = query.getResultList();
		
		return donationList;
	}

}
