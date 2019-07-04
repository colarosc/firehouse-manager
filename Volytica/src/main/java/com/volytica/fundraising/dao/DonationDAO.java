package com.volytica.fundraising.dao;

import java.util.List;

import com.volytica.findraising.model.Donation;

public interface DonationDAO {
	
	public List<Donation> getDonationHistory(int donorId);
	public List<Donation> getDonations(String startDate, String endDate, int campaignId);
}
