package com.volytica.util.model;

public class LookupList extends com.volytica.model.storedprocedure.LookupList {
	
	// version deprecated
	public LookupList() {
		
	}
}

/*
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "LookupList")
public class LookupList {

	@Id
	@Column(name = "LookupListID")
	private int lookupListId;
	
	@Column(name = "Module")
	private String module;
	
	@Column(name = "List")
	private String list;
	
	@Column(name = "ListValue")
	private String listValue;
	
	@Column(name = "StartDate")
	private String startDate;
	
	@Column(name = "EndDate")
	private String endDate;
	
	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private String created;
	
	@Column(name = "UpdatedBy")
	private String updatedBy;
	
	@Column(name = "DisplayOrder")
	private Integer displayOrder;
	
	public LookupList() {
		
	}

	public int getLookupListId() {
		return lookupListId;
	}

	public void setLookupListId(int lookupListId) {
		this.lookupListId = lookupListId;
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

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreated() {
		return created;
	}

	public void setCreated(String created) {
		this.created = created;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public int getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(int displayOrder) {
		this.displayOrder = displayOrder;
	}
	
	
}
*/
