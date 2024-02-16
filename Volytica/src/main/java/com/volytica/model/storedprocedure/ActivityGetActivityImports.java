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
@Table(name = "ActivityGetActivityImports")
public class ActivityGetActivityImports {

	@Id
	@Column(name = "ActivityImportID")
	private Integer activityImportId;
	
	@Column(name = "IncidentDate")
	private String incidentDate;
	
	@Column(name = "IncidentLocation")
	private String incidentLocation;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "Updated")
	private Date updated;
	
	@Transient
	private String startDate;
	
	@Transient
	private String endDate;
	
	@Transient
	private Integer stationId;

	public Integer getActivityImportId() {
		return activityImportId;
	}

	public void setActivityImportId(Integer activityImportId) {
		this.activityImportId = activityImportId;
	}

	public String getIncidentDate() {
		return incidentDate;
	}

	public void setIncidentDate(String incidentDate) {
		this.incidentDate = incidentDate;
	}

	public String getIncidentLocation() {
		return incidentLocation;
	}

	public void setIncidentLocation(String incidentLocation) {
		this.incidentLocation = incidentLocation;
	}

	public String getCreated() {
		return FormatValue.formatDate(created, 2);
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getUpdated() {
		return FormatValue.formatDate(updated, 2);
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}
}
