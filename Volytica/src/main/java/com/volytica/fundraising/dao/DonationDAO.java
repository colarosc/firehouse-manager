package com.volytica.fundraising.dao;

import java.util.List;

import com.volytica.model.storedprocedure.DonationGetDonations;

public interface DonationDAO {

	public List<DonationGetDonations> getDonations(String startDate, String endDate, Integer campaignId, Integer donorId, Integer donationId);
}
