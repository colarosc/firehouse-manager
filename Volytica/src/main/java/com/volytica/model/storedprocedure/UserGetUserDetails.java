package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Table
@Entity(name = "UserGetUserDetails")
public class UserGetUserDetails {

	@Id
	@Column(name = "UserID")
	private int UserID;
	
	@Column(name = "DefaultStationID")
	private int defaultStationId;

	public int getUserID() {
		return UserID;
	}

	public void setUserID(int userID) {
		UserID = userID;
	}

	public int getDefaultStationId() {
		return defaultStationId;
	}

	public void setDefaultStationId(int defaultStationId) {
		this.defaultStationId = defaultStationId;
	}
}
