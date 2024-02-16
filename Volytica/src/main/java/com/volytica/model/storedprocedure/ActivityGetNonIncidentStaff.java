package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "ActivityGetIncidentStaff")
public class ActivityGetNonIncidentStaff {

	@Id
	@Column(name = "StaffID")
	private int staffId;
	
	@Column(name = "DisplayName")
	private String displayName;
	
	@Column(name = "AssignmentPositionID")
	private Integer assignmentPositionId;
	
	@Transient
	private String recentActivity;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public Integer getAssignmentPositionId() {
		return assignmentPositionId;
	}

	public void setAssignmentPositionId(Integer assignmentPositionId) {
		this.assignmentPositionId = assignmentPositionId;
	}

	public String getRecentActivity() {
		return recentActivity;
	}

	public void setRecentActivity(String recentActivity) {
		this.recentActivity = recentActivity;
	}
}
