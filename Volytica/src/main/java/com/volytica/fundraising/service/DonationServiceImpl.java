package com.volytica.fundraising.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.fundraising.dao.DonationDAO;
import com.volytica.model.storedprocedure.DonationGetDonations;

@Service
public class DonationServiceImpl implements DonationService {
	
	@Autowired
	private DonationDAO donationDAO;

	@Override
	@Transactional
	public List<DonationGetDonations> getDonations(String startDate, String endDate, Integer campaignId, Integer donorId, Integer donationId) {
		
		return donationDAO.getDonations(startDate, endDate, campaignId, donorId, donationId);
	}

}
