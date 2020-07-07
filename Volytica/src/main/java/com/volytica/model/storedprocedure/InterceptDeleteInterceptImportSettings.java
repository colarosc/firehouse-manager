package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "InterceptDeleteInterceptImportSettings")
public class InterceptDeleteInterceptImportSettings {

	@Id
	@Column(name = "InterceptImportSettingsID")
	private Integer interceptImportSettingsId;
	
	@Column(name = "ReturnCode")
	private Integer returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;

	public Integer getInterceptImportSettingsId() {
		return interceptImportSettingsId;
	}

	public void setInterceptImportSettingsId(Integer interceptImportSettingsId) {
		this.interceptImportSettingsId = interceptImportSettingsId;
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
