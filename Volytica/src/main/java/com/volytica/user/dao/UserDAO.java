package com.volytica.user.dao;

import java.util.List;

import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserPermissions;
import com.volytica.model.storedprocedure.UserSaveUser;

public interface UserDAO {

	public UserGetUserDetails getUserDetails(String username);
	public UserSaveUser saveUser(UserSaveUser userSaveUser);
	public List<UserGetUserPermissions> getUserPermissions(int userId, int stationId);

}
