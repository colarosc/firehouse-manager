package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SettingsGetActivityTypes")
public class SettingsSaveActivityType {

	@Id
	@Column(name = "ActivityTypeID")
	private int activityTypeId;
	
	@Transient
	private String activityType;
	
	@Transient
	private Integer isIncident;
	
	@Transient
	private String effectiveStart;
	
	@Transient
	private String effectiveEnd;
	
	@Transient
	private Integer stationId;
	
	@Transient
	private Boolean fireIncidentNumberRequired;
	
	@Transient
	private Boolean emsIncidentNumberRequired;
	
	@Transient
	private String username;

	@Column(name = "ReturnCode")
	private Integer returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;

	@Override
	public String toString() {
		return "SettingsSaveActivityType [activityTypeId=" + activityTypeId + ", activityType=" + activityType
				+ ", isIncident=" + isIncident + ", effectiveStart=" + effectiveStart + ", effectiveEnd=" + effectiveEnd
				+ ", stationId=" + stationId + ", fireIncidentNumberRequired=" + fireIncidentNumberRequired
				+ ", emsIncidentNumberRequired=" + emsIncidentNumberRequired + ", username=" + username
				+ ", returnCode=" + returnCode + ", returnMessage=" + returnMessage + "]";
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

	public Integer getIsIncident() {
		return isIncident;
	}

	public void setIsIncident(Integer isIncident) {
		this.isIncident = isIncident;
	}

	public String getEffectiveStart() {
		return effectiveStart;
	}

	public void setEffectiveStart(String effectiveStart) {
		if(effectiveStart == "") {
			effectiveStart = null;
		}
		
		this.effectiveStart = effectiveStart;
	}

	public String getEffectiveEnd() {
		return effectiveEnd;
	}

	public void setEffectiveEnd(String effectiveEnd) {
		if(effectiveEnd == "") {
			effectiveEnd = null;
		}
		
		this.effectiveEnd = effectiveEnd;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}
	
	public Boolean getFireIncidentNumberRequired() {
		return fireIncidentNumberRequired;
	}

	public void setFireIncidentNumberRequired(Boolean fireIncidentNumberRequired) {
		this.fireIncidentNumberRequired = fireIncidentNumberRequired;
	}

	public Boolean getEmsIncidentNumberRequired() {
		return emsIncidentNumberRequired;
	}

	public void setEmsIncidentNumberRequired(Boolean emsIncidentNumberRequired) {
		this.emsIncidentNumberRequired = emsIncidentNumberRequired;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
}
