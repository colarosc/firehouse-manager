package com.volytica.user.dao;

import java.util.List;

import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserRoles;

public interface UserDAO {

	public UserGetUserDetails getUserDetails(String username);
	public List<UserGetUserRoles> getUserRoles(int userId);

}
