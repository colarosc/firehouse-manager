package com.volytica.fundraising.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.DonationGetDonations;
import com.volytica.model.storedprocedure.DonationSaveDonation;

@Repository
public class DonationDAOImpl implements DonationDAO {
	
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public List<DonationGetDonations> getDonations(DonationGetDonations donations) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<DonationGetDonations> query = currentSession.createNativeQuery("EXEC usp_Donation_GetDonations :StartDate, :EndDate, :CampaignID, :DonorID, :DonationID", DonationGetDonations.class);
		query.setParameter("StartDate", donations.getStartDate());
		query.setParameter("EndDate", donations.getEndDate());
		query.setParameter("CampaignID", donations.getCampaignId());
		query.setParameter("DonorID", donations.getDonorId());
		query.setParameter("DonationID", donations.getDonationId());
		
		List<DonationGetDonations> donationList = query.getResultList();
		
		return donationList;
	}
	
	@Override
	public void saveDonation(DonationSaveDonation donation) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<DonationSaveDonation> query = currentSession.createNativeQuery("EXEC usp_Donation_SaveDonation :donorId, :campaignId, :paymentType, :checkNumber, :amount, :username", DonationSaveDonation.class);
		query.setParameter("donorId", donation.getDonorId());
		query.setParameter("campaignId", donation.getCampaignId());
		query.setParameter("paymentType", donation.getPaymentType());
		query.setParameter("checkNumber", donation.getCheckNumber());
		query.setParameter("amount", donation.getAmount());
		query.setParameter("username", SecurityContextHolder.getContext().getAuthentication().getName());
		
		query.executeUpdate();
	}

}
