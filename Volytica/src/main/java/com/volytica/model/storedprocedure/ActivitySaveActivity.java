package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "ActivitySaveActivity")
public class ActivitySaveActivity {

	@Id
	@Column(name = "ActivityID")
	private int activityId;
	
	@Transient
	private Date activityDate;
	
	@Transient
	private Integer activityTypeId;
	
	@Transient
	private String fireIncidentNumber;
	
	@Transient
	private String emsIncidentNumber;
	
	@Transient
	private String incidentLocation;
	
	@Transient
	private String city;
	
	@Transient 
	private String outcome;
	
	@Transient 
	private String destination;
	
	@Transient 
	private String als;
	
	@Transient
	private Integer locked;
	
	@Transient
	private Integer isDeleted;
	
	@Transient 
	private Integer stationId;
	
	@Transient 
	private String externalSourceSystem;
	
	@Transient 
	private String externalSourceId;
	
	@Transient 
	private String username;
	
	@Transient
	private String comment;
	
	@Transient
	private String isIncident;
	
	@Transient
	private Double pointHours;
	
	@Column(name = "ReturnCode")
	private Integer returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;

	public int getActivityId() {
		return activityId;
	}

	public void setActivityId(int activityId) {
		this.activityId = activityId;
	}

	public Date getActivityDate() {
		return activityDate;
	}

	public void setActivityDate(Date activityDate) {
		this.activityDate = activityDate;
	}

	public Integer getActivityTypeId() {
		return activityTypeId;
	}

	public void setActivityTypeId(Integer activityTypeId) {
		this.activityTypeId = activityTypeId;
	}

	public String getFireIncidentNumber() {
		return fireIncidentNumber;
	}

	public void setFireIncidentNumber(String fireIncidentNumber) {
		this.fireIncidentNumber = (fireIncidentNumber != "") ? fireIncidentNumber : null;
	}

	public String getEmsIncidentNumber() {
		return emsIncidentNumber;
	}

	public void setEmsIncidentNumber(String emsIncidentNumber) {
		this.emsIncidentNumber = (emsIncidentNumber != "") ? emsIncidentNumber : null;
	}

	public String getIncidentLocation() {
		return incidentLocation;
	}

	public void setIncidentLocation(String incidentLocation) {
		this.incidentLocation = incidentLocation;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getOutcome() {
		return outcome;
	}

	public void setOutcome(String outcome) {
		this.outcome = outcome;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public String getAls() {
		return als;
	}

	public void setAls(String als) {
		this.als = als;
	}

	public Integer getLocked() {
		return locked;
	}

	public void setLocked(Integer locked) {
		this.locked = locked;
	}

	public Integer getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Integer isDeleted) {
		this.isDeleted = isDeleted;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}

	public String getExternalSourceSystem() {
		return externalSourceSystem;
	}

	public void setExternalSourceSystem(String externalSourceSystem) {
		this.externalSourceSystem = externalSourceSystem;
	}

	public String getExternalSourceId() {
		return externalSourceId;
	}

	public void setExternalSourceId(String externalSourceId) {
		this.externalSourceId = externalSourceId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Double getPointHours() {
		return pointHours;
	}

	public void setPointHours(Double pointHours) {
		this.pointHours = pointHours;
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

	public String getIsIncident() {
		return isIncident;
	}

	public void setIsIncident(String isIncident) {
		this.isIncident = isIncident;
	}
}
