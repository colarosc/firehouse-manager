package com.volytica.user.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fhm.generic.dao.GenericDAO;
import com.volytica.model.storedprocedure.LoginStatistics;
import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserPermissions;
import com.volytica.model.storedprocedure.UserSaveUser;
import com.volytica.user.dao.UserDAO;

@Service
@SuppressWarnings("rawtypes")
public class UserServiceImpl implements UserService {

	@Autowired
	private UserDAO userDAO;
	
	@Autowired
	private GenericDAO genericDAO;
	
	@Override
	@Transactional
	public UserGetUserDetails getUserDetails(String username) {
		
		UserGetUserDetails userDetails = userDAO.getUserDetails(username);
		
		return userDetails;
	}

	@Override
	@Transactional
	public UserSaveUser saveUser(UserSaveUser userSaveUser) {
		
		UserSaveUser userSaveUser2 = userDAO.saveUser(userSaveUser);
		
		return userSaveUser2;
	}
	
	@Override
	@Transactional
	public List<UserGetUserPermissions> getUserPermissions (int userId, int stationId) {
		
		List<UserGetUserPermissions> userRoles = userDAO.getUserPermissions(userId, stationId);
		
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

	@Override
	@Transactional
	public LoginStatistics getLoginScreenStatistics() {
		String query = "EXEC usp_Login_Statistics";
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		
		LoginStatistics stats = new LoginStatistics();
		
		return (LoginStatistics) genericDAO.getSingelResult(stats.getClass(), query, parameters);
	}
}
