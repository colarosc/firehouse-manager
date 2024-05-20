package com.volytica.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.fhm.jasper.JasperReportService;
import com.volytica.activity.service.ActivityService;
import com.volytica.model.storedprocedure.ActivityAssignRole;
import com.volytica.model.storedprocedure.ActivityAssignStaff;
import com.volytica.model.storedprocedure.ActivityDeleteActivity;
import com.volytica.model.storedprocedure.ActivityExportIncidentData;
import com.volytica.model.storedprocedure.ActivityGetActivities;
import com.volytica.model.storedprocedure.ActivityGetActivityDetail;
import com.volytica.model.storedprocedure.ActivityGetActivityImportDetail;
import com.volytica.model.storedprocedure.ActivityGetActivityImports;
import com.volytica.model.storedprocedure.ActivityGetActivityListWithRoles;
import com.volytica.model.storedprocedure.ActivityGetActivityTypes;
import com.volytica.model.storedprocedure.ActivityGetAssignedStaff;
import com.volytica.model.storedprocedure.ActivityGetIncidentApparatus;
import com.volytica.model.storedprocedure.ActivityGetIncidentAssignments;
import com.volytica.model.storedprocedure.ActivityGetIncidentPositions;
import com.volytica.model.storedprocedure.ActivityGetIncidentRoles;
import com.volytica.model.storedprocedure.ActivityGetIncidentStaff;
import com.volytica.model.storedprocedure.ActivityGetIncompleteNFIRS;
import com.volytica.model.storedprocedure.ActivityGetNonIncidentStaff;
import com.volytica.model.storedprocedure.ActivityLockActivity;
import com.volytica.model.storedprocedure.ActivitySaveActivity;
import com.volytica.model.storedprocedure.ActivityUnassignStaff;
import com.volytica.model.storedprocedure.ActivityUnlockActivity;
import com.volytica.model.storedprocedure.LookupListGetListValues;
import com.volytica.util.service.FormatValue;
import com.volytica.util.service.LookupListService;

import java.io.OutputStream;

import net.sf.jasperreports.engine.JRException;

@Controller
@RequestMapping("/Activity")
@Secured({"ROLE_ACTIVITY_READ","ROLE_ACTIVITY_WRITE"})
public class ActivityController {

	static Logger log = Logger.getLogger(ActivityController.class);
	
	@Autowired
	private ActivityService activityService;
	
	@Autowired
	private HttpSession session;
	
	@Autowired
	private LookupListService lookupListService;
	
	@Autowired
	private JasperReportService jasperReportService;
	
	@RequestMapping("")
	public String redirect() {

		return "redirect:/Activity/Incidents";
	}
	
	@RequestMapping("/Incidents")
	public ModelAndView incident(ModelAndView theModel) {
		
		theModel.setViewName("Activity/incident");
		
		return theModel;
	}
	
	@RequestMapping("/NonIncidents")
	public ModelAndView nonIncident(ModelAndView theModel) {
		
		theModel.setViewName("Activity/nonIncident");
		
		return theModel;
	}

	@RequestMapping(path="/GetOpenActivities",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<ActivityGetActivities> getOpenActivities(ActivityGetActivities activity) {
		
		activity.setLocked(0);
		activity.setDefaultStationId((Integer) session.getAttribute("defaultStation"));
		
		return activityService.getActivityList(activity);
	}
	
	@RequestMapping(path="/GetClosedActivities",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<ActivityGetActivities> getClosedActivities(ActivityGetActivities activity, Model model) {
		
		activity.setLocked(1);
		activity.setDefaultStationId((Integer) session.getAttribute("defaultStation"));
		
		return activityService.getActivityList(activity);
	}
	
	@RequestMapping(path="/GetImportedActivities",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<ActivityGetActivityImports> getActivityImportList(ActivityGetActivityImports activityImport, Model model) {
		
		activityImport.setStationId((Integer) session.getAttribute("defaultStation"));
		
		return activityService.getActivityImportList(activityImport);
	}
	
	@PostMapping(path="/SaveActivity",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ActivitySaveActivity saveActivity(ActivitySaveActivity activity) {
		
		activity.setStationId((Integer) session.getAttribute("defaultStation"));
		activity.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activityService.saveActivity(activity);
	}
	
	@PostMapping(path="/LockActivity",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ActivityLockActivity lockActivity(int activityId) {
		
		try {
			archiveIncidentDetailReport(activityId);
		} catch (Exception e) {
			log.error(e);
		}
		
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		return activityService.lockActivity(activityId, stationId, userName);
	}
	
	@PostMapping(path="/UnlockActivity",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ActivityUnlockActivity unlockActivity(int activityId) {
		
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		return activityService.unlockActivity(activityId, stationId, userName);
	}
	
	@GetMapping("/IncidentDetail")
	public ModelAndView getIncidentDetail(ModelAndView model, @RequestParam("activityId") int activityId) {
		
		int stationId = (Integer) session.getAttribute("defaultStation");
		
		try {
			ActivityGetActivityDetail activityDetail = activityService.getActivityDetail(activityId, stationId);
		
			List<ActivityGetIncidentApparatus> apparatus = activityService.getIncidentApparatus(activityId);
			List<ActivityGetIncidentPositions> positions = activityService.getIncidentPositions(activityId, stationId);
			List<ActivityGetIncidentAssignments> assignments = activityService.getIncidentAssignments(activityId);
			List<ActivityGetActivityTypes> incidentType = activityService.getIncidentTypes(activityId, stationId);
			List<LookupListGetListValues> city = lookupListService.getLookupList("Activity", "City", activityDetail.getActivityDate());
			List<LookupListGetListValues> emsOutcome = lookupListService.getLookupList("Activity", "EMSOutcome", activityDetail.getActivityDate());
			List<LookupListGetListValues> als = lookupListService.getLookupList("Activity", "ALS", activityDetail.getActivityDate());
			List<LookupListGetListValues> destination = lookupListService.getLookupList("Activity", "Destination", activityDetail.getActivityDate());
			List<ActivityGetIncidentStaff> staff = activityService.getIncidentStaff(activityId);
			List<ActivityGetIncidentRoles> roles = activityService.getIncidentRoles(activityId, stationId);
			ActivityGetActivityImportDetail importDetail = activityService.getActivityImportDetail(activityDetail.getActivityImportId(), stationId);
			
			model.addObject("activityDetail",activityDetail);
			model.addObject("apparatus", apparatus);
			model.addObject("positions",positions);
			model.addObject("assignments", assignments);
			model.addObject("incidentType", incidentType);
			model.addObject("city", city);
			model.addObject("emsOutcome", emsOutcome);
			model.addObject("als", als);
			model.addObject("destination", destination);
			model.addObject("staff", staff);
			model.addObject("roles", roles);
			model.addObject("importDetail", importDetail);
			model.setViewName("Activity/incidentDetail");
			
			activityId = activityDetail.getActivityId();
			
			return model;
		} catch (Exception e) {
			model.setViewName("/FHM/error");
			
			log.error(e);
			
			return model;
		}
	}
	
	@GetMapping(path="/GetAssignedStaff",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<ActivityGetAssignedStaff> getAssignedStaff(Integer activityId) {
		
		if(activityId == null) {
			activityId = 0;
		}
		
		return activityService.getAssignedStaff(activityId, (Integer) session.getAttribute("defaultStation"));
	}
	
	@PostMapping(path="/AssignStaffToActivity",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ActivityAssignStaff assignStaffToActivity(ActivityAssignStaff assignment) {
		
		assignment.setStationId((Integer) session.getAttribute("defaultStation"));
		assignment.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activityService.assignStaffToActivity(assignment);
	}
	
	@PostMapping(path="/UnassignStaffFromActivity",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ActivityUnassignStaff unassignStaffToActivity(ActivityUnassignStaff assignment) {
		
		assignment.setStationId((Integer) session.getAttribute("defaultStation"));
		assignment.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activityService.unassignStaffToActivity(assignment);
	}
	
	@PostMapping(path="/AssignStaffToRole",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ActivityAssignRole assignStaffToRole(ActivityAssignRole role) {
		
		role.setStationId((Integer) session.getAttribute("defaultStation"));
		role.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activityService.assignStaffToRole(role);
	}
	
	@PostMapping(path="/CreateNewActivity",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ActivitySaveActivity createNewActivity(ActivitySaveActivity activity) {
		
		activity.setStationId((Integer) session.getAttribute("defaultStation"));
		activity.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activityService.saveActivity(activity);
	}
	
	@GetMapping("/NonIncidentDetail")
	public ModelAndView getNonIncidentDetail(ModelAndView theModel, @RequestParam("activityId") int activityId) {
		
		ActivityGetActivityDetail activityDetail = activityService.getActivityDetail(activityId, (Integer) session.getAttribute("defaultStation"));
		List<ActivityGetActivityTypes> activityType = activityService.getNonIncidentTypes(activityId, (Integer) session.getAttribute("defaultStation"));
		List<ActivityGetNonIncidentStaff> staff = activityService.getNonIncidentStaff(activityId, "YES");
		List<ActivityGetNonIncidentStaff> nonRecentStaff = activityService.getNonIncidentStaff(activityId, "NO");
		List<ActivityGetIncidentAssignments> assignments = activityService.getIncidentAssignments(activityId);
		
		theModel.addObject("activityDetail", activityDetail);
		theModel.addObject("activityType", activityType);
		theModel.addObject("staff", staff);
		theModel.addObject("nonRecentStaff", nonRecentStaff);
		theModel.addObject("assignments", assignments);
		theModel.setViewName("Activity/nonIncidentDetail");
		
		return theModel;
	}
	
	@PostMapping(path="/DeleteActivity",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ActivityDeleteActivity deleteActivity(int activityId) {
		
		int stationId = (Integer) session.getAttribute("defaultStation");
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		
		return activityService.deleteActivity(activityId, stationId, userName);
	}
	
	@GetMapping(path="/GetActivityImportDetail",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ActivityGetActivityImportDetail getActivityImportDetail(Integer activityImportId) {
		
		int stationId = (Integer) session.getAttribute("defaultStation");
		
		return activityService.getActivityImportDetail(activityImportId, stationId);
	}
	
	/*@GetMapping("/PrintIncidentDetail")
	public ModelAndView printIncidentDetail(ModelAndView model, @RequestParam("activityId") int activityId) {
		
		int stationId = (Integer) session.getAttribute("defaultStation");
		
		try {
			ActivityGetActivityDetail activityDetail = activityService.getActivityDetail(activityId, stationId);
		
			List<ActivityGetIncidentApparatus> apparatus = activityService.getIncidentApparatus(activityId);
			List<ActivityGetIncidentPositions> positions = activityService.getIncidentPositions(activityId);
			List<ActivityGetIncidentRoles> roles = activityService.getIncidentRoles(activityId, stationId);
			List<ActivityGetAssignedStaff> assignments = activityService.getAssignedStaff(activityId, stationId);
			
			model.addObject("activityDetail",activityDetail);
			model.addObject("apparatus", apparatus);
			model.addObject("positions",positions);
			model.addObject("roles", roles);
			model.setViewName("Activity/incidentDetailPrint");
			
			activityId = activityDetail.getActivityId();
			
			return model;
		} catch (Exception e) {
			model.setViewName("/FHM/error");
			
			return model;
		}
	}*/
	
	@GetMapping("/PrintIncidentDetail")
	public ResponseEntity<byte[]> printIncidentDetailReport(@RequestParam("activityId") int activityId) throws FileNotFoundException, JRException {
		
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		
		Map<String, Object> parameters = new HashMap<>();
		parameters.put("stationId", stationId);
		parameters.put("userName", userName);
		parameters.put("activityId", activityId);
		
		return jasperReportService.printReport("IncidentDetail.jrxml", parameters);
	}
	
	public void archiveIncidentDetailReport(int activityId) throws FileNotFoundException, JRException {
		
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		
		ActivityGetActivityDetail activityDetail = activityService.getActivityDetail(activityId, stationId);
		
		String type = activityDetail.getActivityType();
		String fireInc = activityDetail.getFireIncidentNumber();
		String emsInc = activityDetail.getEmsIncidentNumber();
		String date = activityDetail.getActivityDate().replace("\\", "").replace("/", "").replace("-","");
		String time = activityDetail.getActivityTime().replace(":", "");
		
		if(fireInc == null || fireInc.trim().length() == 0) {
			fireInc = "0000-000000";
		}
		
		if(emsInc == null || emsInc.trim().length() == 0) {
			emsInc = "0000-000000";
		}
		
		// IncidentDetail_1_Fire_F2023-000023_E0000-000000_20230201_012300.pdf
		// IncidentDetail_1_EMS_F0000-000000_E2023-00122_20230201_012300.pdf
		String fileName = "IncidentDetail_" + stationId.toString() + "_" + type + "_F" + fireInc + "_E" + emsInc + "_" + date + "_" + time + ".pdf";
		
		Map<String, Object> parameters = new HashMap<>();
		parameters.put("stationId", stationId);
		parameters.put("activityId", activityId);
		parameters.put("userName", userName);
		parameters.put("department", "Clarks Summit Fire Co.");
		
		jasperReportService.archiveReport("IncidentDetail.jrxml", fileName, "c:\\ReportExport", parameters);
	}
	
	@GetMapping("/PrintStaffActivity")
	public ResponseEntity<byte[]> printStaffActivityReport(@RequestParam("startDate") Date startDate, @RequestParam("endDate") Date endDate) throws FileNotFoundException, JRException {
		
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		String formattedStartDate = FormatValue.formatDate(startDate,5);
		String formattedEndDate = FormatValue.formatDate(endDate,5);
		
		Map<String, Object> parameters = new HashMap<>();
		parameters.put("stationId", stationId);
		parameters.put("startDate", formattedStartDate);
		parameters.put("endDate", formattedEndDate);
		
		return jasperReportService.printReport("StaffActivity.jrxml", parameters);
	}
	
	@GetMapping("/PrintImportDetail")
	public ModelAndView printImportDetail(ModelAndView model, @RequestParam("activityId") int activityId) {
		
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		ActivityGetActivityImportDetail importDetail = activityService.getActivityImportDetail(activityId, stationId);
		
		model.addObject("importDetail", importDetail);
		model.setViewName("Activity/printImportDetail");
		
		return model;
	}
	
	@GetMapping("/IncidentListWithRoles")
	public ModelAndView incidentListWithRoles(ModelAndView theModel) {
		
		theModel.setViewName("Activity/listWithRoles");
		
		return theModel;
	}
	
	@GetMapping(path="/GetIncidentListWithRoles",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<ActivityGetActivityListWithRoles> getIncidentListWithRoles() {
		
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		return activityService.getActivityListWithRoles(stationId);
	}
	
	@GetMapping("/ExportIncidentData")
	public void exportIncidentDataExcel(HttpServletResponse response) throws IOException {
		
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		List<ActivityExportIncidentData> incidentData = activityService.exportIncidentDataExcel(stationId);
		
		 // Create a new Excel workbook
        XSSFWorkbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Data");
        
        // Create header row
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("ActivityID");
        headerRow.createCell(1).setCellValue("ActivityDateTime");
        headerRow.createCell(2).setCellValue("ActivityDate");
        headerRow.createCell(3).setCellValue("ActivityTime");
        headerRow.createCell(4).setCellValue("ActivityYear");
        headerRow.createCell(5).setCellValue("ActivityMonth");
        headerRow.createCell(6).setCellValue("ActivityDay");
        headerRow.createCell(7).setCellValue("ActivityHour");
        headerRow.createCell(8).setCellValue("ActivityMinute");
        headerRow.createCell(9).setCellValue("FirehouseManagerActivityType");
        headerRow.createCell(10).setCellValue("HasFireIncident");
        headerRow.createCell(11).setCellValue("HasEMSIncident");
        headerRow.createCell(12).setCellValue("FireIncidentNumber");
        headerRow.createCell(13).setCellValue("EMSIncidentNumber");
        headerRow.createCell(14).setCellValue("IncidentLocation");
        headerRow.createCell(15).setCellValue("City");
        headerRow.createCell(16).setCellValue("EMSOutcome");
        headerRow.createCell(17).setCellValue("EMSDestination");
        headerRow.createCell(18).setCellValue("EMSALS");
        headerRow.createCell(19).setCellValue("NumberOfResponders");
        
        // Write data rows
        int rowNum = 1;
        
        for (ActivityExportIncidentData data : incidentData) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(data.getActivityId());
            row.createCell(1).setCellValue(data.getActivityDateTime());
            row.createCell(2).setCellValue(data.getActivityDate());
            row.createCell(3).setCellValue(data.getActivityTime());
            row.createCell(4).setCellValue(data.getActivityYear());
            row.createCell(5).setCellValue(data.getActivityMonth());
            row.createCell(6).setCellValue(data.getActivityDay());
            row.createCell(7).setCellValue(data.getActivityHour());
            row.createCell(8).setCellValue(data.getActivityMinute());
            row.createCell(9).setCellValue(data.getFirehouseManagerActivityType());
            row.createCell(10).setCellValue(data.getHasFireIncident());
            row.createCell(11).setCellValue(data.getHasEmsIncident());
            row.createCell(12).setCellValue(data.getFireIncidentNumber());
            row.createCell(13).setCellValue(data.getEmsIncidentNumber());
            row.createCell(14).setCellValue(data.getIncidentLocation());
            row.createCell(15).setCellValue(data.getCity());
            row.createCell(16).setCellValue(data.getEmsOutcome());
            row.createCell(17).setCellValue(data.getEmsDestination());
            row.createCell(18).setCellValue(data.getEmsAls());
            row.createCell(19).setCellValue(data.getNumberOfResponders());
        }
        
        // Set response headers
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=data_export.xlsx");
        
        // Write workbook to response output stream
        OutputStream outputStream = response.getOutputStream();
        workbook.write(outputStream);
        workbook.close();
        outputStream.close();
	}
	
	@GetMapping(path="/IncidentDataJSON",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<ActivityExportIncidentData> incidentDataExport(HttpServletResponse response) throws IOException {
		Integer stationId = (Integer) session.getAttribute("defaultStation");

		return activityService.exportIncidentDataExcel(stationId);
	}
}
