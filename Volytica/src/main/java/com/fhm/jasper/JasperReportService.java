package com.fhm.jasper;

import java.io.FileNotFoundException;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import net.sf.jasperreports.engine.JRException;

public interface JasperReportService {
	public ResponseEntity<byte[]> printReport(String reportTemplate, Map<String, Object> parameters) throws FileNotFoundException, JRException;
	public void archiveReport(String reportTemplate, String fileName, String fileLocation, Map<String, Object> parameters) throws FileNotFoundException, JRException;
}
