package com.volytica.fundraising.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.fundraising.dao.DonorDAO;
import com.volytica.model.storedprocedure.Donor;
import com.volytica.model.storedprocedure.DonorComment;

@Service
public class DonorServiceImpl implements DonorService {

	@Autowired
	private DonorDAO donorDAO;
	
	@Override
	@Transactional
	public List<Donor> getDonors(Donor donor) {
		
		return donorDAO.getDonors(donor);
		
	}

	@Override
	@Transactional
	public Donor getDonor(int donorId) {
		
		return donorDAO.getDonor(donorId);
	}

	@Override
	@Transactional
	public void saveDonor(Donor donor) {
		
		donorDAO.saveDonor(donor);
	}

	@Override
	@Transactional
	public void deleteDonor(int donorId) {
		
		donorDAO.deleteDonor(donorId);
	}

	@Override
	@Transactional
	public List<DonorComment> getDonorComments(int donorId) {
		
		return donorDAO.getDonorComments(donorId);
	}

	@Override
	@Transactional
	public void saveDonorComment(int donorId, String donorComment) {
		
		donorDAO.saveDonorComment(donorId, donorComment);
	}

	@Override
	@Transactional
	public void deleteDonorComment(int donorCommentId) {
		
		donorDAO.deleteDonorComment(donorCommentId);
	}

}
