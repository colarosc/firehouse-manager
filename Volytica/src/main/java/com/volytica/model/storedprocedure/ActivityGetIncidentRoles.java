package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ActivityGetIncidentRoles")
public class ActivityGetIncidentRoles {
	
	@Id
	@Column(name = "LookupListID")
	private int lookupListId;
	
	@Column(name = "ActivityRoleID")
	private Integer activityRoleId;
	
	@Column(name = "StaffID")
	private Integer staffId;
	
	@Column(name = "StaffName")
	private String staffName;
	
	@Column(name = "ListValue")
	private String listValue;

	public int getLookupListId() {
		return lookupListId;
	}

	public void setLookupListId(int lookupListId) {
		this.lookupListId = lookupListId;
	}

	public Integer getActivityRoleId() {
		return activityRoleId;
	}

	public void setActivityRoleId(Integer activityRoleId) {
		this.activityRoleId = activityRoleId;
	}

	public Integer getStaffId() {
		return staffId;
	}

	public void setStaffId(Integer staffId) {
		this.staffId = staffId;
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
