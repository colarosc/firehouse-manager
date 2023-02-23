package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "StaffGetStaff")
//@JsonIgnoreProperties({"incidentNumber","startDate","endDate"})
public class StaffGetStatusDetail {

	@Id
	@Column(name = "StaffStatusID")
	private Integer staffStatusId;
	
	@Column(name = "StaffID")
	private Integer staffId;
	
	@Column(name = "Status")
	private String status;
	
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

	public StaffGetStatusDetail() {
		
	}

	public Integer getStaffStatusId() {
		return staffStatusId;
	}

	public void setStaffStatusID(Integer staffStatusId) {
		this.staffStatusId = staffStatusId;
	}

	public Integer getStaffId() {
		return staffId;
	}

	public void setStaffId(Integer staffId) {
		this.staffId = staffId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getEffectiveStart() {
		return FormatValue.formatDate(effectiveStart,1);
	}

	public void setEffectiveStart(Date effectiveStart) {
		this.effectiveStart = effectiveStart;
	}

	public String getEffectiveEnd() {
		return FormatValue.formatDate(effectiveEnd,1);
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
