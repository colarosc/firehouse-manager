package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name =  "ActivityGetActivityImportDetail")
public class ActivityGetActivityImportDetail {

	@Id
	@Column(name = "ActivityImportID")
	private int activityImportId;
	
	@Column(name = "MessageText")
	private String messageText;
	
	@Column(name = "IncidentIdentifier")
	private String incidentIdentifier;
	
	@Column(name = "IncidentDate")
	private String incidentDate;
	
	@Column(name = "IncidentType")
	private String incidentType;
	
	@Column(name = "FireIncidentNumber")
	private String fireIncidentNumber;
	
	@Column(name = "EMSIncidentNumber")
	private String emsIncidentNumber;
	
	@Column(name = "AssignedUnits")
	private String assignedUnits;
	
	@Column(name = "IncidentLocation")
	private String incidentLocation;
	
	@Column(name = "Narrative")
	private String narrative;
	
	@Column(name = "StationID")
	private Integer stationId;
	
	@Column(name = "Proccessed")
	private Integer proccessed;
	
	@Column(name = "ActivityID")
	private Integer activityId;
	
	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "UpdatedBy")
	private String updatedBy;
	
	@Column(name = "Updated")
	private Date updated;
	
	@Transient
	private Integer returnCode;

	public int getActivityImportId() {
		return activityImportId;
	}

	public void setActivityImportId(int activityImportId) {
		this.activityImportId = activityImportId;
	}

	public String getMessageText() {
		return messageText;
	}

	public void setMessageText(String messageText) {
		this.messageText = messageText;
	}

	public String getIncidentIdentifier() {
		return incidentIdentifier;
	}

	public void setIncidentIdentifier(String incidentIdentifier) {
		this.incidentIdentifier = incidentIdentifier;
	}

	public String getIncidentDate() {
		return incidentDate;
	}

	public void setIncidentDate(String incidentDate) {
		this.incidentDate = incidentDate;
	}

	public String getIncidentType() {
		return incidentType;
	}

	public void setIncidentType(String incidentType) {
		this.incidentType = incidentType;
	}

	public String getFireIncidentNumber() {
		return fireIncidentNumber;
	}

	public void setFireIncidentNumber(String fireIncidentNumber) {
		this.fireIncidentNumber = fireIncidentNumber;
	}

	public String getEmsIncidentNumber() {
		return emsIncidentNumber;
	}

	public void setEmsIncidentNumber(String emsIncidentNumber) {
		this.emsIncidentNumber = emsIncidentNumber;
	}

	public String getAssignedUnits() {
		return assignedUnits;
	}

	public void setAssignedUnits(String assignedUnits) {
		this.assignedUnits = assignedUnits;
	}

	public String getIncidentLocation() {
		return incidentLocation;
	}

	public void setIncidentLocation(String incidentLocation) {
		this.incidentLocation = incidentLocation;
	}

	public String getNarrative() {
		return narrative;
	}

	public void setNarrative(String narrative) {
		this.narrative = narrative;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}

	public Integer getProccessed() {
		return proccessed;
	}

	public void setProccessed(Integer proccessed) {
		this.proccessed = proccessed;
	}

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreated() {
		return FormatValue.formatDate(created, 0);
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
		return FormatValue.formatDate(updated, 0);
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}

	public Integer getReturnCode() {
		return returnCode;
	}

	public void setReturnCode(Integer returnCode) {
		this.returnCode = returnCode;
	}
}
