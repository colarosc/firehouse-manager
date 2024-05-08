package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name =  "ActivityGetIncompleteNFIRS")
public class ActivityGetIncompleteNFIRS {

	@Id
	@Column(name = "IncompleteNFIRSID")
	private int incompleteNFIRSID;
	
	@Column(name = "FireIncidentNumber")
	private String fireIncidentNumber;
	
	@Column(name = "ActivityId")
	private Integer activityId;
	
	@Column(name = "StaffName")
	private String staffName;
	
	@Transient
	private Integer stationId;
	
	@Transient
	private Integer activityRoleId;

	@Override
	public String toString() {
		return "ActivityGetIncompleteNFIRS [incompleteNFIRSID=" + incompleteNFIRSID + ", fireIncidentNumber="
				+ fireIncidentNumber + ", activityId=" + activityId + ", staffName=" + staffName + ", stationId="
				+ stationId + ", activityRoleId=" + activityRoleId + "]";
	}

	public int getIncompleteNFIRSID() {
		return incompleteNFIRSID;
	}

	public void setIncompleteNFIRSID(int incompleteNFIRSID) {
		this.incompleteNFIRSID = incompleteNFIRSID;
	}

	public String getFireIncidentNumber() {
		return fireIncidentNumber;
	}

	public void setFireIncidentNumber(String fireIncidentNumber) {
		this.fireIncidentNumber = fireIncidentNumber;
	}

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public String getStaffName() {
		return staffName;
	}

	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}

	public Integer getActivityRoleId() {
		return activityRoleId;
	}

	public void setActivityRoleId(Integer activityRoleId) {
		this.activityRoleId = activityRoleId;
	}
}
