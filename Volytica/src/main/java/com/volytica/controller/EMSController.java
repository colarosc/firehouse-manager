package com.volytica.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.volytica.ems.service.ClaimsService;
import com.volytica.ems.service.EMSService;
import com.volytica.ems.service.InterceptService;
import com.volytica.ems.service.PCRService;
import com.volytica.model.storedprocedure.EMSGetActivity;
import com.volytica.model.storedprocedure.EMSGetClaims;
import com.volytica.model.storedprocedure.EMSGetDashboardTotals;
import com.volytica.model.storedprocedure.EMSGetPCRStatusList;
import com.volytica.model.storedprocedure.EMSGetPCRs;
import com.volytica.model.storedprocedure.IntercepDeleteIntercept;
import com.volytica.model.storedprocedure.InterceptAssignPCRtoIntercept;
import com.volytica.model.storedprocedure.InterceptAutoApproveInterceptPayment;
import com.volytica.model.storedprocedure.InterceptGetActivityByDate;
import com.volytica.model.storedprocedure.InterceptGetInterceptImportProviders;
import com.volytica.model.storedprocedure.InterceptGetInterceptInvoices;
import com.volytica.model.storedprocedure.InterceptGetInterceptPayments;
import com.volytica.model.storedprocedure.InterceptGetIntercepts;
import com.volytica.model.storedprocedure.InterceptGetListByStatus;
import com.volytica.model.storedprocedure.InterceptProcessApproved;
import com.volytica.model.storedprocedure.InterceptSaveInterceptInvoice;
import com.volytica.model.storedprocedure.InterceptUnassignPCRFromIntercept;
import com.volytica.util.service.FileUploadService;

@Controller
@RequestMapping("/EMS")
@Secured("ROLE_EMS_READ")
public class EMSController {
	
	static Logger log = Logger.getLogger(EMSController.class);
	
	@Autowired
	private PCRService pcrService;
	
	@Autowired
	private ClaimsService claimsService;
	
	@Autowired
	private EMSService emsService;
	
	@Autowired
	private InterceptService interceptService;
	
	@Autowired
	private FileUploadService fileUploadService;
	
	@Autowired
	private HttpSession session;

	@GetMapping("")
	public ModelAndView getMain(ModelAndView theModel) {
		
		log.debug("!!! LOADING EMS HOME PAGE !!!");
		
		EMSGetDashboardTotals dashboardTotals = emsService.getDashboardTotals();
		
		theModel.addObject("dashboardTotals", dashboardTotals);
		theModel.setViewName("EMS/index"); 
	
		return theModel;
	}
	
	@GetMapping("/GetBillingList")
	@ResponseBody
	public String getBillingList(String listType) {
		
		return null;
	}
	
	@RequestMapping("/GetPCRs")
	@ResponseBody
	public List<EMSGetPCRs> getPCRs(Integer pcrId, String externalSourceId, String incidentNumber, String startDate, String endDate, String firstName, String lastName) {
		
		return pcrService.getPCRs(pcrId, externalSourceId, incidentNumber, startDate, endDate, firstName, lastName);
	}
	
	@RequestMapping("/GetClaims")
	@ResponseBody
	public List<EMSGetClaims> getClaims(Integer emsClaimsId, String externalPcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		return claimsService.getClaims(emsClaimsId, externalPcrId, emsIncidentNumber, externalSourceId, startDate, endDate, firstName, lastName);
	}

	@RequestMapping("/GetPCRStatusList")
	@ResponseBody
	public List<EMSGetPCRStatusList> getPCRStatusLists(String status) {
		
		return pcrService.getPCRStatusList(status);
	}
	
	@RequestMapping("/GetIntercepts")
	@ResponseBody
	public List<InterceptGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		return interceptService.getIntercepts(interceptId, pcrId, emsIncidentNumber, externalSourceId, startDate, endDate, firstName, lastName);
	}
	
	@RequestMapping("/GetInterceptStatusList/{status}")
	@ResponseBody
	public List<InterceptGetListByStatus> getInterceptStatusList(@PathVariable("status") String status) {
		
		return interceptService.getInterceptStatusList(status);
	}
	
	@RequestMapping("/GetPossibleInterceptPCRMatch")
	@ResponseBody
	public List<InterceptGetActivityByDate> getActivityByDate(String interceptDate) {
		
		return interceptService.getActivityByDate(interceptDate);
	}
	
	@PostMapping("/SaveIntercept")
	@ResponseBody
	public void saveIntercept(InterceptGetIntercepts intercept) {
		
		interceptService.saveIntercept(intercept);
	}
	
	@PostMapping("/DeleteIntercept")
	@ResponseBody
	public IntercepDeleteIntercept deleteIntercept(IntercepDeleteIntercept intercept) {
		
		return interceptService.deleteIntercept(intercept);
	}
	
	@PostMapping("/AssignPCRtoIntercept")
	@ResponseBody
	public InterceptAssignPCRtoIntercept assignPCRtoIntercept(InterceptAssignPCRtoIntercept intercept) {
		
		return interceptService.assignPCRtoIntercept(intercept);
	}
	
	@PostMapping("/UnassignPCRFromIntercept")
	@ResponseBody
	public InterceptUnassignPCRFromIntercept unassignPCRFromIntercept(InterceptUnassignPCRFromIntercept intercept) {
		
		return interceptService.unassignPCRFromIntercept(intercept);
	}
	
	@RequestMapping("/GetActivity")
	@ResponseBody
	public List<EMSGetActivity> getActivity(int activityId) {
		
		return emsService.getActivity(activityId);
	}
	
	@RequestMapping("/Intercepts")
	public ModelAndView interceptHome(ModelAndView theModel) {
		
		List<InterceptGetInterceptImportProviders> interceptProviders = interceptService.getInterceptImportProviders(1);
		
		theModel.addObject("interceptProviders", interceptProviders);
		theModel.setViewName("EMS/intercept"); 
		
		return theModel;
	}
	
	@PostMapping("/ProcessInterceptPayment")
	@ResponseBody
	public void processInterceptPayment() {
		
		interceptService.processInterceptPayment();
	}
	
	@PostMapping("/ApprovePaymentOverride")
	@ResponseBody
	public void approvePaymentOverride(int interceptId) {
		
		interceptService.approvePaymentOverride(interceptId);
	}
	
	@PostMapping("/AutoApprovePayments")
	@ResponseBody
	public InterceptAutoApproveInterceptPayment autoApprovePayments() {
		
		return interceptService.autoApprovePayments();
	}
	
	@PostMapping("/ProcessApprovedIntercepts")
	@ResponseBody
	public InterceptProcessApproved processApprovedIntercepts() {
		
		return interceptService.processApprovedIntercepts();
	}
	
	@GetMapping("/InterceptInvoices")
	public ModelAndView interceptInvoiceHome(ModelAndView theModel) {
		
		theModel.setViewName("EMS/invoice"); 
		
		return theModel;
	}
	
	@GetMapping("/GetInterceptInvoices")
	@ResponseBody
	public List<InterceptGetInterceptInvoices> getInterceptInvoiceList(Integer interceptInvoiceId) {
		
		return interceptService.getInterceptInvoices(interceptInvoiceId);
	}
	
	@GetMapping("/GetInterceptPayments")
	@ResponseBody
	public List<InterceptGetInterceptPayments> getInterceptInoices(Integer interceptPaymentId, Integer interceptInvoiceId) {
		
		return interceptService.getInterceptPayments(interceptPaymentId, interceptInvoiceId);
	}
	
	@PostMapping("/SaveInterceptInvoice")
	@ResponseBody
	public InterceptSaveInterceptInvoice saveInterceptInvoice(InterceptSaveInterceptInvoice interceptInvoice) {
		
		return interceptService.saveInterceptInvoice(interceptInvoice);
	}
	
	@GetMapping("/PrintInterceptInvoice")
	public ModelAndView printInterceptInvoice(ModelAndView theModel, Integer interceptInvoiceId) {
		
		List<InterceptGetInterceptInvoices> invoice = interceptService.getInterceptInvoices(interceptInvoiceId);
		List<InterceptGetInterceptPayments> payments = interceptService.getInterceptPayments(null, interceptInvoiceId);
		
		theModel.setViewName("EMS/invoicePrint");
		theModel.addObject("invoice", invoice);
		theModel.addObject("payments", payments);
		
		return theModel;
	}
	
	@SuppressWarnings("resource")
	@RequestMapping("/UploadInterceptFile")
	public String uploadInterceptFile(@RequestParam("interceptImportSettingsId") int interceptImportSettingsId,@RequestParam("interceptInvoiceFile") MultipartFile file) throws IOException {
	
		try {
			fileUploadService.uploadInterceptFile(file, interceptImportSettingsId, (Integer) session.getAttribute("defaultStation"));
			
			return "redirect:/EMS/Intercepts";
		} catch (Exception e) {
			
			return "redirect:/EMS/Intercepts#ImportError";
		}
		
	}
}
