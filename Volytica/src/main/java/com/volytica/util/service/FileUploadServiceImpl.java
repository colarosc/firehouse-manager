package com.volytica.util.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.opencsv.bean.ColumnPositionMappingStrategy;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.volytica.model.storedprocedure.InterceptGetInterceptImportSettings;
import com.volytica.model.storedprocedure.InterceptSaveImportIntercept;
import com.volytica.util.dao.FileUploadDAO;
import com.volytica.util.model.CSVFile;

@Service
public class FileUploadServiceImpl implements FileUploadService {
	
	static Logger log = Logger.getLogger(FileUploadServiceImpl.class);
	
	@Autowired
	private FileUploadDAO fileUploadDao;
	
	@Override
	public List<CSVFile> csvFileToList(MultipartFile file, Integer headerRowsToSkip, Integer footerRowsToSkip, Integer skipBlankRows) throws IOException {
		
		String[] mapping = new String[] {"col1","col2","col3","col4","col5","col6","col7","col8","col9","col10","col11","col12","col13","col14","col15","col16","col17","col18","col19","col20","col21","col22","col23","col24","col25","col26","col27","col28","col29","col30","col31","col32","col33","col34","col35","col36","col37","col38","col39","col40"};
		
		ColumnPositionMappingStrategy<CSVFile> strategy = new ColumnPositionMappingStrategy<CSVFile>();
		strategy.setType(CSVFile.class);
		strategy.setColumnMapping(mapping);
		
		Reader reader = new BufferedReader(new InputStreamReader(file.getInputStream()));

		@SuppressWarnings({ "unchecked", "rawtypes" })
		CsvToBean<CSVFile> csvToBean = new CsvToBeanBuilder(reader).withType(CSVFile.class).withIgnoreLeadingWhiteSpace(true).build();
		
		List<CSVFile> fileRows = csvToBean.parse(strategy, reader);
		
		List<CSVFile> clean = new ArrayList<CSVFile>();
		
		Integer row = 1;
		
		for(CSVFile fileRow : fileRows) {
			if(row > headerRowsToSkip || row < footerRowsToSkip) {
				clean.add(fileRow);
			}
				
			row++;
		}

		return clean;
	}

	@Override
	public InterceptGetInterceptImportSettings getAlsInterceptImportSettings(int interceptImportSettingsId, int stationId) {
		
		return fileUploadDao.getAlsInterceptImportSettings(interceptImportSettingsId, stationId);
	}

	@Override
	public void uploadInterceptFile(MultipartFile file, int interceptImportSettingsId, int stationId) throws IOException {
		
		InterceptGetInterceptImportSettings settings = getAlsInterceptImportSettings(interceptImportSettingsId, stationId);

		List<CSVFile> csvFiles = csvFileToList(file,settings.getHeaderRowsToSkip(),settings.getFooterRowsToSkip(),settings.getIgnoreBlankRows());
		
		for(CSVFile intercept : csvFiles) {
			String[] x = intercept.getArray();
			
			InterceptSaveImportIntercept save = new InterceptSaveImportIntercept();
			
			save.setAlsProvider(settings.getAlsProvider());
			save.setInterceptDate(x[settings.getInterceptDateIndex()]);
			save.setPatientName(x[settings.getPatientNameIndex()]);
			save.setCharge(x[settings.getChargeIndex()]);
			save.setExternalSourceId(x[settings.getExternalSourceIdIndex()]);
			
			InterceptSaveImportIntercept result = saveInterceptImport(save);
			
			log.debug("ALS Provider: " + settings.getAlsProvider());
			log.debug("Intercept Date: " + x[settings.getInterceptDateIndex()]);
			log.debug("Patient Name: " + x[settings.getPatientNameIndex()]);
			log.debug("Charge: " + x[settings.getChargeIndex()]);
			log.debug("External Source ID: " + x[settings.getExternalSourceIdIndex()]);
			
			log.debug("Return Code: " + result.getReturnCode());
			log.debug("Return Message: " + result.getReturnMessage());
			log.debug("Intercept ID: " + result.getInterceptId());

		}
	}

	@Override
	public InterceptSaveImportIntercept saveInterceptImport(InterceptSaveImportIntercept intercept) {
		
		return fileUploadDao.saveInterceptImport(intercept);
	}
}
