package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ActivityGetIncidentApparatus")
public class ActivityGetIncidentApparatus {
	
	@Id
	@Column(name = "AssignmentID")
	private int assignmentId;
	
	@Column(name = "AssignmentName")
	private String assignmentName;
	
	@Column(name = "DisplayOrder")
	private Integer displayOrder;
	
	@Column(name = "IsApparatus")
	private int isApparatus;
	
	public ActivityGetIncidentApparatus() {
		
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

	public Integer getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	public int getIsApparatus() {
		return isApparatus;
	}

	public void setIsApparatus(int isApparatus) {
		this.isApparatus = isApparatus;
	}
}
