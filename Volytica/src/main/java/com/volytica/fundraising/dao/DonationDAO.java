package com.volytica.fundraising.dao;

import java.util.List;

import com.volytica.model.storedprocedure.Donation;
import com.volytica.model.storedprocedure.DonationList;

public interface DonationDAO {
	
	public List<Donation> getDonationHistory(int donorId);
	public List<DonationList> getDonations(String startDate, String endDate, int campaignId);
}
