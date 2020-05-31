package com.volytica.fundraising.dao;

import java.util.List;

import javax.persistence.NoResultException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.Donor;
import com.volytica.model.storedprocedure.DonorComment;

@Repository
public class DonorDAOImpl implements DonorDAO {
	
	@Autowired
	private SessionFactory sessionFactory;
	
	//private String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();
	
	@Override
	public List<Donor> getDonors(Donor donor) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Donor> query = currentSession.createNativeQuery("EXEC usp_Donor_SearchDonors :donorId, :businessName, :firstName, :middleInitial, :lastName, :otherFirstName, :otherMiddleInitial, :otherLastName, :phoneNumber, :address1, :address2, :city, :state, :zipCode, :donorType, :noMailer, :doNotMail, :isMember, :unknownDonor",Donor.class);
		query.setParameter("donorId", donor.getDonorId());
		query.setParameter("businessName", donor.getBusinessName());
		query.setParameter("firstName", donor.getFirstName());
		query.setParameter("middleInitial", donor.getMiddleInitial());
		query.setParameter("lastName", donor.getLastName());
		query.setParameter("otherFirstName", donor.getOtherFirstName());
		query.setParameter("otherMiddleInitial", donor.getOtherMiddleInitial());
		query.setParameter("otherLastName", donor.getOtherLastName());
		query.setParameter("phoneNumber", donor.getPhoneNumber());
		query.setParameter("address1", donor.getAddress1());
		query.setParameter("address2", donor.getAddress2());
		query.setParameter("city", donor.getCity());
		query.setParameter("state", donor.getState());
		query.setParameter("zipCode", donor.getZipCode());
		query.setParameter("donorType", donor.getDonorType());
		query.setParameter("noMailer", donor.getNoMailer());
		query.setParameter("doNotMail", donor.getDoNotMail());
		query.setParameter("isMember", donor.getIsMember());
		query.setParameter("unknownDonor", donor.getUnknownDonor());
		
		List<Donor> donors = query.getResultList();
		
		return donors;
	}

	@Override
	public Donor getDonor(int donorId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Donor> query = currentSession.createNativeQuery("EXEC usp_Donor_GetDonor :donorId",Donor.class);
		query.setParameter("donorId", donorId);
		
		try {
			Donor donorDetail = query.getSingleResult();
			return donorDetail;
		}
		catch(NoResultException ex) {
			return null;
		}
	}

	@Override
	public void saveDonor(Donor donor) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Donor> query = currentSession.createNativeQuery("EXEC usp_Donor_SaveDonor :donorId, :businessName, :prefix, :firstName, :middleInitial, :lastName, :suffix, :otherPrefix, :otherFirstName, :otherMiddleInitial, :otherLastName, :otherSuffix, :phoneNumber, :address1, :address2, :city, :state, :zipCode, :coverageArea, :donorType, :noMailer, :doNotMail, :isMember, :unknownDonor, :isDeleted, :username",Donor.class);
		query.setParameter("donorId", donor.getDonorId());
		query.setParameter("businessName", donor.getBusinessName());
		query.setParameter("prefix", donor.getPrefix());
		query.setParameter("firstName", donor.getFirstName());
		query.setParameter("middleInitial", donor.getMiddleInitial());
		query.setParameter("lastName", donor.getLastName());
		query.setParameter("suffix", donor.getSuffix());
		query.setParameter("otherPrefix", donor.getOtherPrefix());
		query.setParameter("otherFirstName", donor.getOtherFirstName());
		query.setParameter("otherMiddleInitial", donor.getOtherMiddleInitial());
		query.setParameter("otherLastName", donor.getOtherLastName());
		query.setParameter("otherSuffix", donor.getOtherSuffix());
		query.setParameter("phoneNumber", donor.getPhoneNumber());
		query.setParameter("address1", donor.getAddress1());
		query.setParameter("address2", donor.getAddress2());
		query.setParameter("city", donor.getCity());
		query.setParameter("state", donor.getState());
		query.setParameter("zipCode", donor.getZipCode());
		query.setParameter("coverageArea", donor.getCoverageArea());
		query.setParameter("donorType", donor.getDonorType());
		query.setParameter("noMailer", donor.getNoMailer());
		query.setParameter("doNotMail", donor.getDoNotMail());
		query.setParameter("isMember", donor.getIsMember());
		query.setParameter("unknownDonor", donor.getUnknownDonor());
		query.setParameter("isDeleted", "0");
		query.setParameter("username", SecurityContextHolder.getContext().getAuthentication().getName());
		query.executeUpdate();
	}

	@Override
	public void deleteDonor(int donorId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Donor> query = currentSession.createNativeQuery("EXEC usp_Donor_DeleteDonor :donorId",Donor.class);
		query.setParameter("donorId", donorId);
		query.executeUpdate();
	}

	@Override
	public List<DonorComment> getDonorComments(int donorId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<DonorComment> query = currentSession.createNativeQuery("EXEC usp_Donor_GetComments :donorId",DonorComment.class);
		query.setParameter("donorId", donorId);
		
		List<DonorComment> donorComments = query.getResultList();
		
		return donorComments;
	}

	@Override
	public void saveDonorComment(int donorId, String donorComment) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Donor> query = currentSession.createNativeQuery("EXEC usp_Donor_SaveComment :donorId, :donorComment, :userName",Donor.class);
		query.setParameter("donorId", donorId);
		query.setParameter("donorComment", donorComment);
		query.setParameter("userName",SecurityContextHolder.getContext().getAuthentication().getName());
		query.executeUpdate();
	}

	@Override
	public void deleteDonorComment(int donorCommentId) {
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<Donor> query = currentSession.createNativeQuery("EXEC usp_Donor_DeleteComment :donorCommentId, :username",Donor.class);
		query.setParameter("donorCommentId", donorCommentId);
		query.setParameter("username", SecurityContextHolder.getContext().getAuthentication().getName());
		query.executeUpdate();
	}
	
}
