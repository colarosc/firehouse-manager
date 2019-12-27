package com.volytica.model.storedprocedure;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ActivityGetActivities")
public class ActivityGetActivities {

	@Id
	@Column(name = "ActivityID")
	private Integer activityId;
	
	@Column(name = "ActivityDate")
	private Date activityDate;
	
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
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "Updated")
	private Date updated;

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public String getActivityDate() {
		
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm");
			String date = simpleDateFormat.format(activityDate);
			
			return date;
		} catch(Exception e) {
			return null;
		}
	}

	public void setActivityDate(Date activityDate) {
		this.activityDate = activityDate;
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
}
