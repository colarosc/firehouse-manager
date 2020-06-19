package com.volytica.util.dao;

import com.volytica.model.storedprocedure.InterceptGetInterceptImportSettings;
import com.volytica.model.storedprocedure.InterceptSaveImportIntercept;

public interface FileUploadDAO {
	public InterceptGetInterceptImportSettings getAlsInterceptImportSettings(int interceptImportSettingsId, int stationId);
	public InterceptSaveImportIntercept saveInterceptImport(InterceptSaveImportIntercept intercept);
}
