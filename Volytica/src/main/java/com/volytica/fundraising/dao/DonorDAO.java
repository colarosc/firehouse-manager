package com.volytica.fundraising.dao;

import java.util.List;

import com.volytica.entities.Donor;
import com.volytica.entities.DonorComment;

public interface DonorDAO {
	
	public List<Donor> getDonors(Donor donor);
	public Donor getDonor(int donorId);
	public void saveDonor(Donor donor);
	public void deleteDonor(int donorId);
	public List<DonorComment> getDonorComments(int donorId);
	public void saveDonorComment(int donorId, String donorComment);
	public void deleteDonorComment(int donorCommentId);
	
}
