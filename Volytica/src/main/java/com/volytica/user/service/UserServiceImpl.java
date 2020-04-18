package com.volytica.user.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserRoles;
import com.volytica.user.dao.UserDAO;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserDAO userDAO;
	
	@Override
	@Transactional
	public UserGetUserDetails getUserDetails(String username) {
		
		UserGetUserDetails userDetails = userDAO.getUserDetails(username);
		
		return userDetails;
	}

	@Override
	@Transactional
	public List<UserGetUserRoles> getUserRoles(int userId) {
		
		List<UserGetUserRoles> userRoles = userDAO.getUserRoles(userId);
		
		return userRoles;
	}

	@Override
	@Transactional
	public void getUserDepartments(int userId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	@Transactional
	public void getUserStations(int userId) {
		// TODO Auto-generated method stub
		
	}
}
