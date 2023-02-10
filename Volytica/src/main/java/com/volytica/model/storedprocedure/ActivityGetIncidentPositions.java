package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ActivityGetIncidentPositions")
public class ActivityGetIncidentPositions {

	@Id
	@Column(name = "AssignmentPositionID")
	private int assignmentPositionId;
	
	@Column(name = "AssignmentID")
	private int assignmentId;
	
	@Column(name = "AssignmentName")
	private String assignmentName ;
	
	@Column(name = "AssignmentAbbrevitation")
	private String assignmentAbbrevitation ;
	
	@Column(name = "PositionName")
	private String positionName ;
	
	@Column(name = "PositionAbbrevitation")
	private String positionAbbreviation;
	
	@Column(name = "StaffID")
	private Integer staffId;
	
	@Column(name = "StaffName")
	private String staffName;
	
	@Column(name = "IsApparatus")
	private int isApparatus;
	
	public ActivityGetIncidentPositions() {
		
	}

	public int getAssignmentPositionId() {
		return assignmentPositionId;
	}

	public void setAssignmentPositionId(int assignmentPositionId) {
		this.assignmentPositionId = assignmentPositionId;
	}

	public int getAssignmentId() {
		return assignmentId;
	}

	public void setAssignmentId(int assignmentId) {
		this.assignmentId = assignmentId;
	}

	public String getAssignmentName() {
		return assignmentName;
	}

	public void setAssignmentName(String assignmentName) {
		this.assignmentName = assignmentName;
	}

	public String getAssignmentAbbrevitation() {
		return assignmentAbbrevitation;
	}

	public void setAssignmentAbbrevitation(String assignmentAbbrevitation) {
		this.assignmentAbbrevitation = assignmentAbbrevitation;
	}

	public String getPositionName() {
		return positionName;
	}

	public void setPositionName(String positionName) {
		this.positionName = positionName;
	}

	public String getPositionAbbreviation() {
		return positionAbbreviation;
	}

	public void setPositionAbbreviation(String positionAbbreviation) {
		this.positionAbbreviation = positionAbbreviation;
	}

	public Integer getStaffId() {
		return staffId;
	}

	public void setStaffId(Integer staffId) {
		this.staffId = staffId;
	}

	public String getStaffName() {
		return staffName;
	}

	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	public int getIsApparatus() {
		return isApparatus;
	}

	public void setIsApparatus(int isApparatus) {
		this.isApparatus = isApparatus;
	}
}
