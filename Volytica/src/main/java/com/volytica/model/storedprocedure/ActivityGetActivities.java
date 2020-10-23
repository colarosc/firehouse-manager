package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "ActivityGetActivities")
@JsonIgnoreProperties({"incidentNumber","startDate","endDate"})
public class ActivityGetActivities {

	@Id
	@Column(name = "ActivityID")
	private Integer activityId;
	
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
	
	@Column(name = "Locked")
	private Integer locked;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "Updated")
	private Date updated;
	
	@Transient
	private Integer isIncident;
	
	@Transient
	private String incidentNumber;
	
	@Transient
	private String startDate;
	
	@Transient
	private String endDate;
	
	@Transient
	private Integer defaultStationId;

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public String getActivityDate() {
		
		return FormatValue.formatDate(activityDate, 2);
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

	public Integer getLocked() {
		return locked;
	}

	public void setLocked(Integer locked) {
		this.locked = locked;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public Date getUpdated() {
		return updated;
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}

	@Transient
	public Integer getIsIncident() {
		return isIncident;
	}

	@Transient
	public void setIsIncident(Integer isIncident) {
		this.isIncident = isIncident;
	}
	
	@Transient
	public String getIncidentNumber() {
		return incidentNumber;
	}

	@Transient
	public void setIncidentNumber(String incidentNumber) {
		this.incidentNumber = incidentNumber;
	}
	
	@Transient
	public String getStartDate() {
		return startDate;
	}

	@Transient
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	
	@Transient
	public String getEndDate() {
		return endDate;
	}

	@Transient
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public Integer getDefaultStationId() {
		return defaultStationId;
	}

	public void setDefaultStationId(Integer defaultStationId) {
		this.defaultStationId = defaultStationId;
	}
}
