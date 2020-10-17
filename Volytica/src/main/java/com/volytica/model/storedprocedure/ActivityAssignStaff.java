package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name =  "ActivityAssignStaff")
public class ActivityAssignStaff {

	@Id
	@Column(name = "ReturnCode")
	private int returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;
	
	@Column(name = "ActivityId")
	private Integer activityId;
	
	@Column(name = "StaffId")
	private Integer staffId;
	
	@Column(name = "AssignmentPositionID")
	private Integer assignmentPositionId;
	
	@Transient
	private Integer stationId;
	
	@Transient
	private String username;
	
	@Transient
	private Integer override;

	public int getReturnCode() {
		return returnCode;
	}

	public void setReturnCode(int returnCode) {
		this.returnCode = returnCode;
	}

	public String getReturnMessage() {
		return returnMessage;
	}

	public void setReturnMessage(String returnMessage) {
		this.returnMessage = returnMessage;
	}

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public Integer getStaffId() {
		return staffId;
	}

	public void setStaffId(Integer staffId) {
		this.staffId = staffId;
	}

	public Integer getAssignmentPositionId() {
		return assignmentPositionId;
	}

	public void setAssignmentPositionId(Integer assignmentPositionId) {
		this.assignmentPositionId = assignmentPositionId;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Integer getOverride() {
		return override;
	}

	public void setOverride(Integer override) {
		this.override = override;
	}
}
