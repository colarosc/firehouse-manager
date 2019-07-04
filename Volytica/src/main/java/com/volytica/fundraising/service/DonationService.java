package com.volytica.fundraising.service;

import java.util.List;

import com.volytica.findraising.model.Donation;

public interface DonationService {
	
	public List<Donation> getDonationHistory(int donorId);
	public List<Donation> getDonations(String startDate, String endDate, int campaignId);
}
