package com.volytica.user.dao;

import java.util.List;

import javax.persistence.NoResultException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserPermissions;
import com.volytica.model.storedprocedure.UserSaveUser;

@Repository
public class UserDAOImpl implements UserDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public UserGetUserDetails getUserDetails(String username) {

		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<UserGetUserDetails> query = currentSession.createNativeQuery("EXEC usp_User_GetUserDetails :username", UserGetUserDetails.class);
		query.setParameter("username", username);
		
		UserGetUserDetails userDetails = query.getSingleResult();
		
		try {
			
			return userDetails;
		}
		catch(NoResultException ex) {
			return null;
		}
	}
	
	@Override
	public UserSaveUser saveUser(UserSaveUser userSaveUser) {

		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<UserSaveUser> query = currentSession.createNativeQuery("EXEC usp_User_SaveUser :UserID, :Username, :Password, :ExternalID", UserSaveUser.class);
		query.setParameter("UserID", userSaveUser.getUserId());
		query.setParameter("Username", userSaveUser.getUsername());
		query.setParameter("Password", userSaveUser.getPassword());
		query.setParameter("ExternalID", userSaveUser.getExternalId());
		
		UserSaveUser result = query.getSingleResult();
		
		try {
			
			return result;
		}
		catch(NoResultException ex) {
			return null;
		}
	}

	@Override
	public List<UserGetUserPermissions> getUserPermissions(int UserId, int stationId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<UserGetUserPermissions> query = currentSession.createNativeQuery("EXEC usp_User_GetUserPermissions :UserID, :StationID", UserGetUserPermissions.class);
		query.setParameter("UserID", UserId);
		query.setParameter("StationID", stationId);
		
		List<UserGetUserPermissions> result = query.getResultList();
		
		return result;
	}
	
}
