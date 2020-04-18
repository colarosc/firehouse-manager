package com.volytica.user.service;

import java.util.List;

import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserRoles;

public interface UserService{
	public UserGetUserDetails getUserDetails(String username);
	public List<UserGetUserRoles> getUserRoles(int userId);
	public void getUserDepartments(int userId);
	public void getUserStations(int userId);
}
