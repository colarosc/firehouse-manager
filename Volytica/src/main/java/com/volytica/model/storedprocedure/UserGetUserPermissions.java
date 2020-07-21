package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Table
@Entity(name = "UserGetUserPermission")
public class UserGetUserPermissions {

	@Id
	@Column(name = "RowNumber")
	private int rowNumber;
	
	@Column(name = "StationPermissionID")
	private int stationPermissionId;

	@Column(name = "PermissionName")
	private String permissionName;
	
	@Transient
	private int userId;
	
	public int getRowNumber() {
		return rowNumber;
	}

	public void setRowNumber(int rowNumber) {
		this.rowNumber = rowNumber;
	}

	public int getStationPermissionId() {
		return stationPermissionId;
	}

	public void setStationPermissionId(int stationPermissionId) {
		this.stationPermissionId = stationPermissionId;
	}

	public String getPermissionName() {
		return permissionName;
	}

	public void setPermissionName(String permissionName) {
		this.permissionName = permissionName;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

}
