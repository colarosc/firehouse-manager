package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "InterceptGetInterceptImportSettings")
public class InterceptGetInterceptImportSettings {

	@Id
	@Column(name = "InterceptImportSettingsID")
	private int interceptImportSettingsId;
	
	@Column(name = "ALSProvider")
	private String alsProvider;
	
	@Column(name = "IgnoreBlankRows")
	private Integer ignoreBlankRows;
	
	@Column(name = "HeaderRowsToSkip")
	private Integer headerRowsToSkip;
	
	@Column(name = "FooterRowsToSkip")
	private Integer footerRowsToSkip;

	@Column(name = "InterceptDateIndex")
	private Integer interceptDateIndex;
	
	@Column(name = "PatientNameIndex")
	private Integer patientNameIndex;
	
	@Column(name = "ChargeIndex")
	private Integer chargeIndex;
	
	@Column(name = "ExternalSourceIDIndex")
	private Integer externalSourceIdIndex;
	
	@Column(name = "ExternalSourceSystem")
	private String externalSourceSystem;

	public InterceptGetInterceptImportSettings() {

	}

	public int getInterceptImportSettingsId() {
		return interceptImportSettingsId;
	}

	public void setInterceptImportSettingsId(int interceptImportSettingsId) {
		this.interceptImportSettingsId = interceptImportSettingsId;
	}

	public String getAlsProvider() {
		return alsProvider;
	}

	public void setAlsProvider(String alsProvider) {
		this.alsProvider = alsProvider;
	}

	public Integer getIgnoreBlankRows() {
		return ignoreBlankRows;
	}

	public void setIgnoreBlankRows(Integer ignoreBlankRows) {
		this.ignoreBlankRows = ignoreBlankRows;
	}

	public Integer getHeaderRowsToSkip() {
		return headerRowsToSkip;
	}

	public void setHeaderRowsToSkip(Integer headerRowsToSkip) {
		this.headerRowsToSkip = headerRowsToSkip;
	}

	public Integer getFooterRowsToSkip() {
		return footerRowsToSkip;
	}

	public void setFooterRowsToSkip(Integer footerRowsToSkip) {
		this.footerRowsToSkip = footerRowsToSkip;
	}

	public Integer getInterceptDateIndex() {
		return interceptDateIndex;
	}

	public void setInterceptDateIndex(Integer interceptDateIndex) {
		this.interceptDateIndex = interceptDateIndex;
	}

	public Integer getPatientNameIndex() {
		return patientNameIndex;
	}

	public void setPatientNameIndex(Integer patientNameIndex) {
		this.patientNameIndex = patientNameIndex;
	}

	public Integer getChargeIndex() {
		return chargeIndex;
	}

	public void setChargeIndex(Integer chargeIndex) {
		this.chargeIndex = chargeIndex;
	}

	public Integer getExternalSourceIdIndex() {
		return externalSourceIdIndex;
	}

	public void setExternalSourceIDIndex(Integer externalSourceIdIndex) {
		this.externalSourceIdIndex = externalSourceIdIndex;
	}

	public String getExternalSourceSystem() {
		return externalSourceSystem;
	}

	public void setExternalSourceSystem(String externalSourceSystem) {
		this.externalSourceSystem = externalSourceSystem;
	}

	public void setExternalSourceIdIndex(Integer externalSourceIdIndex) {
		this.externalSourceIdIndex = externalSourceIdIndex;
	}	
}
