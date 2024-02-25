package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Table
@Entity(name = "LookupListGetListValues")
public class LookupListGetListValues {

	@Id
	@Column(name = "LookupListID")
	private int lookupListID;
	
	@Column(name = "Module")
	private String module;
	
	@Column(name = "List")
	private String list;
	
	@Column(name = "ListValue")
	private String listValue;
	
	@Column(name = "DisplayOrder")
	private String column;
	
	@Column(name = "StartDate")
	private Date startDate;
	
	@Column(name = "EndDate")
	private Date endDate;
	
	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "UpdatedBy")
	private String updatedBY;
	
	@Column(name = "Updated")
	private Date updated;
	
	@Transient
	private Date useDate;

	public int getLookupListID() {
		return lookupListID;
	}

	public void setLookupListID(int lookupListID) {
		this.lookupListID = lookupListID;
	}

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
	}

	public String getList() {
		return list;
	}

	public void setList(String list) {
		this.list = list;
	}

	public String getListValue() {
		return listValue;
	}

	public void setListValue(String listValue) {
		this.listValue = listValue;
	}

	public String getColumn() {
		return column;
	}

	public void setColumn(String column) {
		this.column = column;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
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

	public String getUpdatedBY() {
		return updatedBY;
	}

	public void setUpdatedBY(String updatedBY) {
		this.updatedBY = updatedBY;
	}

	public Date getUpdated() {
		return updated;
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}  
	
	public void setUseDate(Date useDate) {
		this.useDate = useDate;
	}
}
