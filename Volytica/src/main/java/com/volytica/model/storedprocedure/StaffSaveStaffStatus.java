package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "StaffSaveStaffStatus")
public class StaffSaveStaffStatus {

	@Id
	@Column(name = "StaffStatusID")
	private int staffStatusId;		
			
	@Transient
	private int staffId;
	
	@Transient
	private String status;
	
	@Transient
	private Date effectiveStart;
	
	@Transient
	private Date effectiveEnd;
	
	@Transient
	private String username;
	
	@Transient
	private int stationId;
	
	@Column(name = "ReturnCode")
	private Integer returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;

	public StaffSaveStaffStatus() {
		
	}

	public int getStaffStatusId() {
		return staffStatusId;
	}

	public void setStaffStatusId(int staffStatusId) {
		this.staffStatusId = staffStatusId;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getEffectiveStart() {
		return effectiveStart;
	}

	public void setEffectiveStart(Date effectiveStart) {
		this.effectiveStart = effectiveStart;
	}

	public Date getEffectiveEnd() {
		return effectiveEnd;
	}

	public void setEffectiveEnd(Date effectiveEnd) {
		this.effectiveEnd = effectiveEnd;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public int getStationId() {
		return stationId;
	}

	public void setStationId(int stationId) {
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
