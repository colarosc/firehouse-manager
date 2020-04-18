package com.volytica.user.dao;

import java.util.List;

import javax.persistence.NoResultException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserRoles;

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
	public List<UserGetUserRoles> getUserRoles(int userId){
		
		Session currentSession = sessionFactory.getCurrentSession();
		
		Query<UserGetUserRoles> query = currentSession.createNativeQuery("EXEC usp_User_", UserGetUserRoles.class);
		query.setParameter("userId", userId);
		
		List<UserGetUserRoles> userRoles = query.getResultList();
		
		return userRoles;
	}
	
}
