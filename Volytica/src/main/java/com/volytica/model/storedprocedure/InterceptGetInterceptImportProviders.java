package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "InterceptGetInterceptImportProviders")
public class InterceptGetInterceptImportProviders {

	@Id
	@Column(name = "InterceptImportSettingsID")
	private int interceptImportSettingsId;
	
	@Column(name = "ALSProvider")
	private String alsProvider;
	
	@Column(name = "ExternalSourceSystem")
	private String externalSourceSystem;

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

	public String getExternalSourceSystem() {
		return externalSourceSystem;
	}

	public void setExternalSourceSystem(String externalSourceSystem) {
		this.externalSourceSystem = externalSourceSystem;
	}
}
