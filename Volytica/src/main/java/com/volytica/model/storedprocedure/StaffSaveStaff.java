package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "StaffSaveStaff")
public class StaffSaveStaff {

	@Id
	@Column(name = "StaffID")
	private Integer staffId;		
			
	@Transient
	private String firstName; 
	
	@Transient
	private String lastName; 
	
	@Transient
	private String prefix; 
	
	@Transient
	private String suffix; 
	
	@Transient
	private String mi; 
	
	@Transient
	private String username; 
	
	@Transient
	private Integer stationId; 
	
	@Column(name = "ReturnCode")
	private Integer returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;

	public StaffSaveStaff() {
		
	}

	@Override
	public String toString() {
		return "StaffSaveStaff [staffId=" + staffId + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", prefix=" + prefix + ", suffix=" + suffix + ", mi=" + mi + ", username=" + username + ", stationId="
				+ stationId + ", returnCode=" + returnCode + ", returnMessage=" + returnMessage + "]";
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getSuffix() {
		return suffix;
	}

	public void setSuffix(String suffix) {
		this.suffix = suffix;
	}

	public String getMi() {
		return mi;
	}

	public void setMi(String mi) {
		this.mi = mi;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}

	public Integer getReturnCode() {
		return returnCode;
	}

	public void setReturnCode(Integer returnCode) {
		this.returnCode = returnCode;
	}

	public String getReturnMessage() {
		return returnMessage;
	}

	public void setReturnMessage(String returnMessage) {
		this.returnMessage = returnMessage;
	}
}
