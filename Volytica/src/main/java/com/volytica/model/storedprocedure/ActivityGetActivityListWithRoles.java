package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "ActivityGetActivityListWithRoles")
public class ActivityGetActivityListWithRoles {

	@Id
	@Column(name = "ActivityID")
	private Integer activityId;
	
	@Column(name = "ActivityDate")
	private Date activityDate;
	
	@Column(name = "FireIncidentNumber")
	private String fireIncidentNumber;

	@Column(name = "StaffName")
	private String staffName;
	
	@Column(name = "ListValue")
	private String listValue;

	@Override
	public String toString() {
		return "ActivityGetActivityListWithRoles [activityId=" + activityId + ", activityDate=" + activityDate
				+ ", fireIncidentNumber=" + fireIncidentNumber + ", staffName=" + staffName + ", listValue=" + listValue
				+ "]";
	}

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public String getActivityDate() {
		return FormatValue.formatDate(activityDate, "MM/dd/yyyy HH:mm");
	}

	public void setActivityDate(Date activityDate) {
		this.activityDate = activityDate;
	}

	public String getFireIncidentNumber() {
		return fireIncidentNumber;
	}

	public void setFireIncidentNumber(String fireIncidentNumber) {
		this.fireIncidentNumber = fireIncidentNumber;
	}

	public String getStaffName() {
		return staffName;
	}

	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	public String getListValue() {
		return listValue;
	}

	public void setListValue(String listValue) {
		this.listValue = listValue;
	}
}
