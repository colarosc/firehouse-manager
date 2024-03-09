package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SettingsSaveLookupListValue")
public class SettingsSaveLookupListValue {

	@Id
	@Column(name = "LookupListID")
	private Integer lookupListId;
	
	@Transient
	private String module;
	
	@Transient
	private String list;
	
	@Transient
	private String listCode;
	
	@Transient
	private String listValue;
	
	@Transient
	private String startDate;
	
	@Transient
	private String endDate;
	
	@Transient
	private Integer stationId;
	
	@Transient
	private String username;
	
	@Column(name = "ReturnCode")
	private Integer returnCode; 
	
	@Column(name = "ReturnMessage")
	private String returnMessage;

	@Override
	public String toString() {
		return "SettingsSaveLookupListValue [lookupListId=" + lookupListId + ", module=" + module + ", list=" + list
				+ ", listCode=" + listCode + ", listValue=" + listValue + ", startDate=" + startDate + ", endDate="
				+ endDate + ", stationId=" + stationId + ", username=" + username + ", returnCode=" + returnCode
				+ ", returnMessage=" + returnMessage + "]";
	}

	public Integer getLookupListId() {
		return lookupListId;
	}
	
	public void setLookupListId(Integer lookupListId) {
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
		if(endDate == "") {
			endDate = null;
		}
		
		this.endDate = endDate;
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
}
