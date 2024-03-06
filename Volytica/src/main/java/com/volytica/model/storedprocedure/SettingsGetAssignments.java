package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "SettingsGetAssignments")
public class SettingsGetAssignments {
	
	@Id
	@Column(name = "AssignmentID")
	private Integer assignmentId;
	
	@Column(name = "AssignmentName")
	private String assignmentName;
	
	@Column(name = "AssignmentAbbreviation")
	private String assignmentAbbreviation;
	
	@Column(name = "EffectiveStart")
	private Date effectiveStart;
	
	@Column(name = "EffectiveEnd")
	private Date effectiveEnd;
	
	@Column(name = "StationID")
	private Integer stationId;
	
	@Column(name = "ShowInIncident")
	private Integer showInIncident;
	
	@Column(name = "DisplayOrder")
	private Integer displayOrder;
	
	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "UpdatedBy")
	private String updatedBy;
	
	@Column(name = "Updated")
	private Date updated;

	@Override
	public String toString() {
		return "SettingsGetAssignments [assignmentId=" + assignmentId + ", assignmentName=" + assignmentName
				+ ", assignmentAbbreviation=" + assignmentAbbreviation + ", effectiveStart=" + effectiveStart
				+ ", effectiveEnd=" + effectiveEnd + ", stationID=" + stationId + ", showInIncident=" + showInIncident
				+ ", displayOrder=" + displayOrder + ", createdBy=" + createdBy + ", created=" + created
				+ ", updatedBy=" + updatedBy + ", updated=" + updated + "]";
	}

	public Integer getAssignmentId() {
		return assignmentId;
	}

	public void setAssignmentId(Integer assignmentId) {
		this.assignmentId = assignmentId;
	}

	public String getAssignmentName() {
		return assignmentName;
	}

	public void setAssignmentName(String assignmentName) {
		this.assignmentName = assignmentName;
	}

	public String getAssignmentAbbreviation() {
		return assignmentAbbreviation;
	}

	public void setAssignmentAbbreviation(String assignmentAbbreviation) {
		this.assignmentAbbreviation = assignmentAbbreviation;
	}

	public String getEffectiveStart() {
		return FormatValue.formatDate(effectiveStart, 2);
	}

	public void setEffectiveStart(Date effectiveStart) {
		this.effectiveStart = effectiveStart;
	}

	public String getEffectiveEnd() {
		return FormatValue.formatDate(effectiveEnd, 2);
	}

	public void setEffectiveEnd(Date effectiveEnd) {
		this.effectiveEnd = effectiveEnd;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}

	public Integer getShowInIncident() {
		return showInIncident;
	}

	public void setShowInIncident(Integer showInIncident) {
		this.showInIncident = showInIncident;
	}

	public Integer getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreated() {
		return FormatValue.formatDate(created, 2);
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getUpdated() {
		return FormatValue.formatDate(updated, 2);
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}
}
