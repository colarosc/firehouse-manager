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
}
