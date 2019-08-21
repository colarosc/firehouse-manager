package com.volytica.fundraising.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.fundraising.dao.DonationDAO;
import com.volytica.model.storedprocedure.DonationGetDonations;
import com.volytica.model.storedprocedure.DonationSaveDonation;

@Service
public class DonationServiceImpl implements DonationService {
	
	@Autowired
	private DonationDAO donationDAO;

	@Override
	@Transactional
	public List<DonationGetDonations> getDonations(DonationGetDonations donations) {
		
		return donationDAO.getDonations(donations);
	}

	@Override
	@Transactional
	public void saveDonation(DonationSaveDonation donation) {
		
		donationDAO.saveDonation(donation);
	}

}
