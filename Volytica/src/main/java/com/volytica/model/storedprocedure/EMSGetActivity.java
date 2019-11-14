package com.volytica.model.storedprocedure;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMSGetActivity")
public class EMSGetActivity {
	
	@Id
	@Column(name = "ActivityID")
	public Integer activityId;
	
	@Column(name = "ActivityDate")
	public Date activityDate;
	
	@Column(name = "ActivityType")
	public String activityType;
	
	@Column(name = "FireIncidentNumber")
	public String fireIncidentNumber;
	
	@Column(name = "EMSIncidentNumber")
	public String emsIncidentNumber;
	
	@Column(name = "IncidentLocation")
	public String incidentLocation;
	
	@Column(name = "City")
	public String city;
	
	@Column(name = "Outcome")
	public String outcome;
	
	@Column(name = "Destination")
	public String destination;
	
	@Column(name = "ALS")
	public String als;
	
	@Column(name = "PCRRequired")
	public Integer pcrRequired;
	
	@Column(name = "PCRBillable")
	public Integer pcrBillable;
	
	@Column(name = "ExternalSourceSystem")
	public String externalSourceSystem;
	
	@Column(name = "ExternalSourceID")
	public String externalSourceId;
	
	@Column(name = "Officer")
	public String officer;
	
	@Column(name = "Driver")
	public String driver;
	
	@Column(name = "Created")
	public Date created;
	
	@Column(name = "Updated")
	public Date updated;

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public String getActivityDate() {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
		String date = simpleDateFormat.format(activityDate);
		
		return date;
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

	public Integer getPcrRequired() {
		return pcrRequired;
	}

	public void setPcrRequired(Integer pcrRequired) {
		this.pcrRequired = pcrRequired;
	}

	public Integer getPcrBillable() {
		return pcrBillable;
	}

	public void setPcrBillable(Integer pcrBillable) {
		this.pcrBillable = pcrBillable;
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

	public String getOfficer() {
		return officer;
	}

	public void setOfficer(String officer) {
		this.officer = officer;
	}

	public String getDriver() {
		return driver;
	}

	public void setDriver(String driver) {
		this.driver = driver;
	}

	public String getCreated() {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
		String date = simpleDateFormat.format(created);
		
		return date;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getUpdated() {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
		String date = simpleDateFormat.format(updated);
		
		return date;
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}
}
