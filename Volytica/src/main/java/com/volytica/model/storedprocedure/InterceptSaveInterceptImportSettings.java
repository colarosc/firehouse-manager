package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "InterceptSaveInterceptImportSettings")
public class InterceptSaveInterceptImportSettings {

	@Id
	@Column(name = "InterceptImportSettingsID")
	private Integer interceptImportSettingsId;
	
	@Column(name = "ReturnCode")
	private Integer returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;
	
	@Transient
	private String alsProvider;
	
	@Transient
	private String ExternalSourceSystem;
	
	@Transient
	private String ignoreBlankRows;
	
	@Transient
	private String headerRowsToSkip;
	
	@Transient
	private String footerRowsToSkip;
	
	@Transient
	private String interceptDateIndex;
	
	@Transient
	private String patientNameIndex;
	
	@Transient
	private String chargeIndex;
	
	@Transient
	private String externalSourceIdIndex;
	
	@Transient
	private Integer stationId;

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

	public String getAlsProvider() {
		return alsProvider;
	}

	public void setAlsProvider(String alsProvider) {
		this.alsProvider = alsProvider;
	}

	public String getExternalSourceSystem() {
		return ExternalSourceSystem;
	}

	public void setExternalSourceSystem(String externalSourceSystem) {
		ExternalSourceSystem = externalSourceSystem;
	}

	public String getIgnoreBlankRows() {
		return ignoreBlankRows;
	}

	public void setIgnoreBlankRows(String ignoreBlankRows) {
		this.ignoreBlankRows = ignoreBlankRows;
	}

	public String getHeaderRowsToSkip() {
		return headerRowsToSkip;
	}

	public void setHeaderRowsToSkip(String headerRowsToSkip) {
		this.headerRowsToSkip = headerRowsToSkip;
	}

	public String getFooterRowsToSkip() {
		return footerRowsToSkip;
	}

	public void setFooterRowsToSkip(String footerRowsToSkip) {
		this.footerRowsToSkip = footerRowsToSkip;
	}

	public String getInterceptDateIndex() {
		return interceptDateIndex;
	}

	public void setInterceptDateIndex(String interceptDateIndex) {
		this.interceptDateIndex = interceptDateIndex;
	}

	public String getPatientNameIndex() {
		return patientNameIndex;
	}

	public void setPatientNameIndex(String patientNameIndex) {
		this.patientNameIndex = patientNameIndex;
	}

	public String getChargeIndex() {
		return chargeIndex;
	}

	public void setChargeIndex(String chargeIndex) {
		this.chargeIndex = chargeIndex;
	}

	public String getExternalSourceIdIndex() {
		return externalSourceIdIndex;
	}

	public void setExternalSourceIdIndex(String externalSourceIdIndex) {
		this.externalSourceIdIndex = externalSourceIdIndex;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}
}
