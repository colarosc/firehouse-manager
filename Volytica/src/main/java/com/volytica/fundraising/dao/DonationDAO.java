package com.volytica.fundraising.dao;

import java.util.List;

import com.volytica.model.storedprocedure.DonationGetDonations;
import com.volytica.model.storedprocedure.DonationSaveDonation;

public interface DonationDAO {

	public List<DonationGetDonations> getDonations(DonationGetDonations donations);
	public void saveDonation(DonationSaveDonation donation);
}
