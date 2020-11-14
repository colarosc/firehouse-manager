package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Table
@Entity(name = "LookupListSaveListValue")
public class LookupListSaveListValue {

	@Id
	@Column(name = "ReturnCode")
	private Integer returnCode; 
	
	@Column(name = "ReturnMessage")
	private String returnMessage;
	
	@Transient
	private int lookupListId; 
	
	@Transient
	private String module;
	
	@Transient
	private String list;
	
	@Transient
	private String listCode;
	
	@Transient
	private String listValueString;
	
	@Transient
	private Date effectiveStart;
	
	@Transient 
	private Date effectiveEnd;
	
	@Transient
	private Integer displayOrder;
	
	@Transient
	private Integer stationId;
	
	@Transient
	private String username;

	public Integer getReturnCode() {
		return returnCode;
	}

	public void setReturnCode(Integer returnCode) {
		this.returnCode = returnCode;
	}

	public String getReturnMessage() {
		return returnMessage;
	}

	public void setReturnMessage(String returnMessage) {
		this.returnMessage = returnMessage;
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

	public String getListCode() {
		return listCode;
	}

	public void setListCode(String listCode) {
		this.listCode = listCode;
	}

	public String getListValueString() {
		return listValueString;
	}

	public void setListValueString(String listValueString) {
		this.listValueString = listValueString;
	}

	public Date getEffectiveStart() {
		return effectiveStart;
	}

	public void setEffectiveStart(Date effectiveStart) {
		this.effectiveStart = effectiveStart;
	}

	public Date getEffectiveEnd() {
		return effectiveEnd;
	}

	public void setEffectiveEnd(Date effectiveEnd) {
		this.effectiveEnd = effectiveEnd;
	}

	public Integer getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
}
