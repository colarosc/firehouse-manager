package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "SettingsGetLookupListValues")
public class SettingsGetLookupListValues {

	@Id
	@Column(name = "LookupListID")
	private Integer lookupListId;
	
	@Column(name = "Module")
	private String module;
	
	@Column(name = "List")
	private String list;
	
	@Column(name = "ListCode")
	private String listCode;
	
	@Column(name = "ListValue")
	private String listValue;
	
	@Column(name = "StartDate")
	private Date startDate;
	
	@Column(name = "EndDate")
	private Date endDate;
	
	@Column(name = "StationID")
	private Integer stationId;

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
		return FormatValue.formatDate(startDate, 1);
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return FormatValue.formatDate(endDate, 1);
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}
}
