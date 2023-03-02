package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "StaffSaveStaffStatus")
public class StaffSaveStaffStatus {

	@Id
	@Column(name = "StaffStatusID")
	private Integer staffStatusId;		
			
	@Transient
	private Integer staffId;
	
	@Transient
	private String status;
	
	@Transient
	private String effectiveStart;
	
	@Transient
	private String effectiveEnd;
	
	@Transient
	private String username;
	
	@Transient
	private Integer stationId;
	
	@Column(name = "ReturnCode")
	private Integer returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;

	public Integer getStaffStatusId() {
		return staffStatusId;
	}

	public void setStaffStatusId(Integer staffStatusId) {
		this.staffStatusId = staffStatusId;
	}

	public Integer getStaffId() {
		return staffId;
	}

	public void setStaffId(Integer staffId) {
		this.staffId = staffId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getEffectiveStart() {
		return effectiveStart;
	}

	public void setEffectiveStart(String effectiveStart) {
		this.effectiveStart = FormatValue.emptyToNull(effectiveStart);
	}

	public String getEffectiveEnd() {
		return effectiveEnd;
	}

	public void setEffectiveEnd(String effectiveEnd) {
		this.effectiveEnd = FormatValue.emptyToNull(effectiveEnd);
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
