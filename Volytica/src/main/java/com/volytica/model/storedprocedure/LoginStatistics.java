package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "ActivityExportIncidentData")
public class LoginStatistics {

	@Id
	@Column(name = "ID")
	private Integer id;
	
	@Column(name = "IncidentCount")
	private Integer incidentCount;
	
	@Column(name = "StaffMemberResponses")
	private Integer staffMemberResponses;

	@Override
	public String toString() {
		return "LoginStatistics [id=" + id + ", incidentCount=" + incidentCount + ", staffMemberResponses="
				+ staffMemberResponses + "]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getIncidentCount() {
		return FormatValue.formatNumberWithSeperator(incidentCount == null ? 0 : incidentCount);
	}

	public void setIncidentCount(Integer incidentCount) {
		this.incidentCount = incidentCount;
	}

	public String getStaffMemberResponses() {
		return FormatValue.formatNumberWithSeperator(staffMemberResponses == null ? 0 : staffMemberResponses);
	}

	public void setStaffMemberResponses(Integer staffMemberResponses) {
		this.staffMemberResponses = staffMemberResponses;
	}
}
