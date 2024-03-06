package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "SettingsGetPositions")
public class SettingsGetPositions {

	@Id
	@Column(name = "PositionID")
	private Integer positionID;
	
	@Column(name = "PositionName")
	private String positionName;
	
	@Column(name = "PositionAbbrevitation")
	private String positionAbbrevitation;
	
	@Column(name = "EffectiveStart")
	private Date effectiveStart;
	
	@Column(name = "EffectiveEnd")
	private Date effectiveEnd;
	
	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "UpdatedBy")
	private String updatedBy;
	
	@Column(name = "Updated")
	private Date updated;
	
	@Column(name = "StationID")
	private Integer stationID;

	@Override
	public String toString() {
		return "SettingsGetPositions [positionID=" + positionID + ", positionName=" + positionName
				+ ", positionAbbrevitation=" + positionAbbrevitation + ", effectiveStart=" + effectiveStart
				+ ", effectiveEnd=" + effectiveEnd + ", createdBy=" + createdBy + ", created=" + created
				+ ", updatedBy=" + updatedBy + ", updated=" + updated + ", stationID=" + stationID + "]";
	}

	public Integer getPositionID() {
		return positionID;
	}

	public void setPositionID(Integer positionID) {
		this.positionID = positionID;
	}

	public String getPositionName() {
		return positionName;
	}

	public void setPositionName(String positionName) {
		this.positionName = positionName;
	}

	public String getPositionAbbrevitation() {
		return positionAbbrevitation;
	}

	public void setPositionAbbrevitation(String positionAbbrevitation) {
		this.positionAbbrevitation = positionAbbrevitation;
	}

	public String getEffectiveStart() {
		return FormatValue.formatDate(effectiveStart, 2);
	}

	public void setEffectiveStart(Date effectiveStart) {
		this.effectiveStart = effectiveStart;
	}

	public String getEffectiveEnd() {
		return FormatValue.formatDate(effectiveEnd, 2);
	}

	public void setEffectiveEnd(Date effectiveEnd) {
		this.effectiveEnd = effectiveEnd;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreated() {
		return FormatValue.formatDate(created, 2);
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

	public String getUpdated() {
		return FormatValue.formatDate(updated, 2);
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}

	public Integer getStationID() {
		return stationID;
	}

	public void setStationID(Integer stationID) {
		this.stationID = stationID;
	}
}
