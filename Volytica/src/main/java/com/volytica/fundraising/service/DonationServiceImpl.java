package com.volytica.fundraising.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.fundraising.dao.DonationDAO;
import com.volytica.model.storedprocedure.Donation;
import com.volytica.model.storedprocedure.DonationList;

@Service
public class DonationServiceImpl implements DonationService {
	
	@Autowired
	private DonationDAO donationDAO;

	@Override
	@Transactional
	public List<Donation> getDonationHistory(int donorId) {
		
		return donationDAO.getDonationHistory(donorId);
	}

	@Override
	@Transactional
	public List<DonationList> getDonations(String startDate, String endDate, int campaignId) {
		
		return donationDAO.getDonations(startDate, endDate, campaignId);
	}

}
