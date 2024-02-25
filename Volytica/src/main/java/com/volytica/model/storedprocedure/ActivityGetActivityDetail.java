package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "ActivityGetActivityDetail")
public class ActivityGetActivityDetail {

	@Id
	@Column(name = "ActivityID")
	private int activityId;
	
	@Column(name = "ActivityDate")
	private Date activityDate;

	@Column(name = "ActivityTypeID")
	private Integer activityTypeId;
	
	@Column(name = "ActivityType")
	private String activityType;

	@Column(name = "FireIncidentNumber")
	private String fireIncidentNumber;
	
	@Column(name = "EMSIncidentNumber")
	private String emsIncidentNumber;

	@Column(name = "IncidentLocation")
	private String incidentLocation;

	@Column(name = "City")
	private String city;

	@Column(name = "Outcome")
	private String outcome;

	@Column(name = "Destination")
	private String destination;

	@Column(name = "ALS")
	private String als;

	@Column(name = "Locked")
	private String locked;

	@Column(name = "Created")
	private Date created;

	@Column(name = "Updated")
	private Date updated;

	@Column(name = "Comment")
	private String comment;
	
	@Column(name = "PointHours")
	private Double pointHours;
	
	@Column(name = "ActivityImportID")
	private Integer activityImportId;
	
	public ActivityGetActivityDetail() {
		
	}

	public int getActivityId() {
		return activityId;
	}

	public void setActivityId(int activityId) {
		this.activityId = activityId;
	}

	public String getActivityDate() {
		return FormatValue.formatDate(activityDate, 1);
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
	
	public String getActivityType() {
		return activityType;
	}

	public void setActivityType(String activityType) {
		this.activityType = activityType;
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

	public String getLocked() {
		return locked;
	}

	public void setLocked(String locked) {
		this.locked = locked;
	}

	public String getCreated() {
		return FormatValue.formatDate(created, 0);
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getUpdated() {
		return FormatValue.formatDate(updated, 0);
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}
	
	public String getActivityTime() {
		return FormatValue.formatDate(activityDate, 4);
	}

	public Double getPointHours() {
		return pointHours;
	}

	public void setPointHours(Double pointHours) {
		this.pointHours = pointHours;
	}

	public Integer getActivityImportId() {
		return activityImportId;
	}

	public void setActivityImportId(Integer activityImportId) {
		this.activityImportId = activityImportId;
	}
}
