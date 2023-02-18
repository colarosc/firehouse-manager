package com.fhm.jasper;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import com.volytica.controller.ActivityController;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@Service
public class JasperReportServiceImpl implements JasperReportService {
	
	static Logger log = Logger.getLogger(ActivityController.class);
	
	private JasperPrint generateReport(String reportTemplate, Map<String, Object> parameters) throws FileNotFoundException, JRException, SQLException {

		Properties properties = new Properties();
		properties.setProperty("user", "jasper");
		properties.setProperty("password", "jasper");
		
		Connection connection = DriverManager.getConnection("jdbc:sqlserver://datawarehouse.csfire.net:1433;databaseName=Volytica", properties);
		
		File file = ResourceUtils.getFile("classpath:" + reportTemplate);

		JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
		
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, connection);
		
		return jasperPrint;
	}
	
	@Override
	public ResponseEntity<byte[]> printReport(String reportTemplate, Map<String, Object> parameters) throws FileNotFoundException, JRException  {
		
		try{
			JasperPrint report = generateReport(reportTemplate, parameters);
		
			byte[] data = JasperExportManager.exportReportToPdf(report);
			
			HttpHeaders headers = new HttpHeaders();
			
			// Display report in window
			headers.set(HttpHeaders.CONTENT_TYPE, "inline;filename=IncidentDetail.pdf");
			
			// Download report to local disk
			//headers.setContentDispositionFormData("filename", "employees-details.pdf");
			
			headers.setContentType(MediaType.APPLICATION_PDF);
			
			return ResponseEntity.ok().headers(headers).body(data);
		} catch(SQLException e) {
			log.error(e);
			
			return null;
		}
	}
	
	@Override
	public void archiveReport(String reportTemplate, String fileName, String fileLocation, Map<String, Object> parameters) throws FileNotFoundException, JRException  {
		String file = fileLocation + "\\" + fileName;
		
		// temp
		//file = "C:\\Users\\Cameron\\OneDrive\\Desktop\\save_report.pdf";
		
		//JasperPrint report = generateReport(reportTemplate);
		
		try {
			JasperExportManager.exportReportToPdfFile(generateReport(reportTemplate, null), file);
		} catch (SQLException e) {
			log.error(e);
		}
	}
}
