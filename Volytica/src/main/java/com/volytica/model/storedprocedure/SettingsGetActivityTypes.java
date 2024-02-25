package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "SettingsGetActivityTypes")
public class SettingsGetActivityTypes {

	@Id
	@Column(name = "ActivityTypeID")
	private int activityTypeId;
	
	@Column(name = "ActivityType")
	private String activityTypeString;
	
	@Column(name = "IsIncident")
	private Integer isIncident;
	
	@Column(name = "EffectiveStart")
	private Date effectiveStart;
	
	@Column(name = "EffectiveEnd")
	private Date effectiveEnd;
	
	@Column(name = "StationID")
	private Integer stationId;
	
	@Column(name = "StationName")
	private String stationName;
	
	@Column(name = "FireIncidentNumberRequired")
	private Boolean fireIncidentNumberRequired;
	
	@Column(name = "EMSIncidentNumberRequired")
	private Boolean emsIncidentNumberRequired;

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

	public int getActivityTypeId() {
		return activityTypeId;
	}

	public void setActivityTypeId(int activityTypeId) {
		this.activityTypeId = activityTypeId;
	}

	public String getActivityTypeString() {
		return activityTypeString;
	}

	public void setActivityTypeString(String activityTypeString) {
		this.activityTypeString = activityTypeString;
	}

	public String getIsIncident() {
		if(this.isIncident == 1) {
			return "Incident";
		} else {
			return "Non-Incident";
		}
	}
	
	public Integer getIsIncidentBool() {
		return this.isIncident;
	}

	public void setIsIncident(Integer isIncident) {
		this.isIncident = isIncident;
	}

	public String getEffectiveStart() {
		return FormatValue.formatDate(effectiveStart, 1);
	}

	public void setEffectiveStart(Date effectiveStart) {
		this.effectiveStart = effectiveStart;
	}

	public String getEffectiveEnd() {
		return FormatValue.formatDate(effectiveEnd, 1);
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

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}
}
