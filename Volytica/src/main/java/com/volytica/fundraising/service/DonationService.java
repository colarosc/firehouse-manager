package com.volytica.fundraising.service;

import java.util.List;

import com.volytica.model.storedprocedure.DonationGetDonations;

public interface DonationService {
	
	public List<DonationGetDonations> getDonations(String startDate, String endDate, Integer campaignId, Integer donorId, Integer donationId);
}
