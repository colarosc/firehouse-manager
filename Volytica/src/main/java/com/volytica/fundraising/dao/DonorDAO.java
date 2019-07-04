package com.volytica.fundraising.dao;

import java.util.List;

import com.volytica.findraising.model.Donor;
import com.volytica.findraising.model.DonorComment;

public interface DonorDAO {
	
	public List<Donor> getDonors(Donor donor);
	public Donor getDonor(int donorId);
	public void saveDonor(Donor donor);
	public void deleteDonor(int donorId);
	public List<DonorComment> getDonorComments(int donorId);
	
}
