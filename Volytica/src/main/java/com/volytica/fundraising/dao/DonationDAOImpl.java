package com.volytica.fundraising.dao;

import java.util.List;

import javax.persistence.StoredProcedureQuery;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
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
		
		Query<DonationGetDonations> query = currentSession.createNativeQuery("EXEC usp_Donation_GetDonations :startDate, :endDate, :campaignId, :donorId, :donationId", DonationGetDonations.class);
		query.setParameter("startDate", donations.getStartDate());
		query.setParameter("endDate", donations.getEndDate());
		query.setParameter("campaignId", donations.getCampaignId());
		query.setParameter("donorId", donations.getDonorId());
		query.setParameter("donationId", donations.getDonationId());
		
		List<DonationGetDonations> donationList = query.getResultList();
		
		return donationList;
	}
	
	@Override
	public void saveDonation(DonationSaveDonation donation) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<DonationSaveDonation> query = currentSession.createNativeQuery("EXEC usp_Donation_SaveDonation :donorId, :campaignId, :paymentType, :checkNumber, :amount", DonationSaveDonation.class);
		query.setParameter("donorId", donation.getDonorId());
		query.setParameter("campaignId", donation.getCampaignId());
		query.setParameter("paymentType", donation.getPaymentType());
		query.setParameter("checkNumber", donation.getCheckNumber());
		query.setParameter("amount", donation.getAmount());
		query.executeUpdate();
	}

}
