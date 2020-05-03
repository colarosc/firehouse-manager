package com.volytica.model.table;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity(name = "Activity")
public class Activity {
	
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
	
	@Column(name = "City")
	private String city;
	
	@Column(name = "Outcome")
	private String outcome;
	
	@Column(name = "ALS")
	private String als;
	
	@Column(name = "Locked")
	private Integer locked;
	
	@Column(name = "PCRRequired")
	private Integer pcrRequired;
	
	@Column(name = "PCRBillable")
	private Integer pcrBillable;
	
	@Column(name = "IsDeleted")
	private Integer isDeleted;
	
	@Column(name = "ExternalSourceSystem")
	private String externalSourceSystem;
	
	@Column(name = "ExternalSourceID")
	private String externalSourceId;
	
	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "UpdatedBy")
	private String updatedBy;
	
	@Column(name = "Updated")
	private Date updated;
	
	public Activity() {
		
	}

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public Date getActivityDate() {
		return activityDate;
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

	public Integer getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Integer isDeleted) {
		this.isDeleted = isDeleted;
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

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreated() {
		return created;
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

	public Date getUpdated() {
		return updated;
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}
}
