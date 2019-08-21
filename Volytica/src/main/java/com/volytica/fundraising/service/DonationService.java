package com.volytica.fundraising.service;

import java.util.List;

import com.volytica.model.storedprocedure.DonationGetDonations;
import com.volytica.model.storedprocedure.DonationSaveDonation;

public interface DonationService {
	
	public List<DonationGetDonations> getDonations(DonationGetDonations donations);
	public void saveDonation(DonationSaveDonation donation);
}
