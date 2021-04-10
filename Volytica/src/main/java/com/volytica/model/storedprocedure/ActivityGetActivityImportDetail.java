package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name =  "ActivityGetActivityImportDetail")
public class ActivityGetActivityImportDetail {

	@Id
	@Column(name = "ActivityImportID")
	private int activityImportId;
	
	@Column(name = "MessageText")
	private String messageText;
	
	@Column(name = "ActivityId")
	private Integer activityId;
	
	@Column(name = "StationID")
	private Integer stationId;

	public int getActivityImportId() {
		return activityImportId;
	}

	public void setActivityImportId(int activityImportId) {
		this.activityImportId = activityImportId;
	}

	public String getMessageText() {
		return messageText;
	}

	public void setMessageText(String messageText) {
		this.messageText = messageText;
	}

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}
}
