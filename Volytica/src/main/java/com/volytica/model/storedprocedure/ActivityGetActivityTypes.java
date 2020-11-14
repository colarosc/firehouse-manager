package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Activity_GetActivityTypes")
public class ActivityGetActivityTypes {

	@Id
	@Column(name = "ActivityTypeID")
	private int activityTypeId;
	
	@Column(name = "ActivityType")
	private String activityType;
	
	@Column(name = "FireIncidentNumberRequired")
	private String fireIncidentNumberRequired;
	
	@Column(name = "EMSIncidentNumberRequired")
	private String emsIncidentNumberRequired;
	
	@Column(name = "OutcomeRequired")
	private String outcomeRequired;
	
	@Column(name = "DestinationRequired")
	private String destinationRequired;
	
	@Column(name = "ALSRequired")
	private String alsRequired;

	public int getActivityTypeId() {
		return activityTypeId;
	}

	public void setActivityTypeId(int activityTypeId) {
		this.activityTypeId = activityTypeId;
	}

	public String getActivityType() {
		return activityType;
	}

	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}

	public String getFireIncidentNumberRequired() {
		return fireIncidentNumberRequired;
	}

	public void setFireIncidentNumberRequired(String fireIncidentNumberRequired) {
		this.fireIncidentNumberRequired = fireIncidentNumberRequired;
	}

	public String getEmsIncidentNumberRequired() {
		return emsIncidentNumberRequired;
	}

	public void setEmsIncidentNumberRequired(String emsIncidentNumberRequired) {
		this.emsIncidentNumberRequired = emsIncidentNumberRequired;
	}

	public String getOutcomeRequired() {
		return outcomeRequired;
	}

	public void setOutcomeRequired(String outcomeRequired) {
		this.outcomeRequired = outcomeRequired;
	}

	public String getDestinationRequired() {
		return destinationRequired;
	}

	public void setDestinationRequired(String destinationRequired) {
		this.destinationRequired = destinationRequired;
	}

	public String getAlsRequired() {
		return alsRequired;
	}

	public void setAlsRequired(String alsRequired) {
		this.alsRequired = alsRequired;
	}
}
