package com.volytica.user.service;

import java.util.List;

import com.volytica.model.storedprocedure.LoginStatistics;
import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserPermissions;
import com.volytica.model.storedprocedure.UserSaveUser;

public interface UserService{
	public UserGetUserDetails getUserDetails(String username);
	public UserSaveUser saveUser(UserSaveUser userSaveUser);
	public List<UserGetUserPermissions> getUserPermissions(int userId, int stationId);
	public void getUserDepartments(int userId);
	public void getUserStations(int userId);
	public LoginStatistics getLoginScreenStatistics();
}
