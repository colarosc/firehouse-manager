package com.volytica.util.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.volytica.model.storedprocedure.InterceptGetInterceptImportSettings;
import com.volytica.model.storedprocedure.InterceptSaveImportIntercept;
import com.volytica.util.model.CSVFile;

public interface FileUploadService {
	public List<CSVFile> csvFileToList(MultipartFile file, Integer headerRowsToSkip, Integer footerRowsToSkip, Integer skipBlankRows) throws IOException;
	public InterceptGetInterceptImportSettings getAlsInterceptImportSettings(int interceptImportSettingsId, int stationId);
	public void uploadInterceptFile(MultipartFile file, int interceptImportSettingsId, int stationId) throws IOException;
	public InterceptSaveImportIntercept saveInterceptImport(InterceptSaveImportIntercept intercept);
}
