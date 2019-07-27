package com.volytica.fundraising.service;

import java.util.List;

import com.volytica.model.storedprocedure.Donor;
import com.volytica.model.storedprocedure.DonorComment;

public interface DonorService {
	
	public List<Donor> getDonors(Donor donor);
	public Donor getDonor(int donorId);
	public void saveDonor(Donor donor);
	public void deleteDonor(int donorId);
	public List<DonorComment> getDonorComments(int donorId);
	public void saveDonorComment(int donorId, String donorComment);
	public void deleteDonorComment(int donorCommentId);
	
}
