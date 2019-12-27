package com.volytica.controller;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.collections4.Put;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import com.opencsv.exceptions.CsvDataTypeMismatchException;
import com.opencsv.exceptions.CsvRequiredFieldEmptyException;
import com.volytica.fundraising.service.CampaignService;
import com.volytica.fundraising.service.DonationService;
import com.volytica.fundraising.service.DonorService;
import com.volytica.fundraising.service.MailingService;
import com.volytica.model.storedprocedure.CampaignGetCampaigns;
import com.volytica.model.storedprocedure.DonationGetDonations;
import com.volytica.model.storedprocedure.DonationSaveDonation;
import com.volytica.model.storedprocedure.Donor;
import com.volytica.model.storedprocedure.DonorComment;
import com.volytica.model.storedprocedure.LookupList;
import com.volytica.model.storedprocedure.MailingGetMailingList;
import com.volytica.util.service.LookupListService;

@Controller
@SessionAttributes("currentCampaign")
@RequestMapping("/Fundraising")
public class FundraisingController {

	static Logger log = Logger.getLogger(FundraisingController.class);
	
	@Autowired
	private DonorService donorService;
	
	@Autowired
	private CampaignService campaignService;
	
	@Autowired
	private DonationService donationService;
	
	@Autowired
	private LookupListService lookupListService;
	
	@Autowired
	private MailingService mailingService;

	// Fundraising home
	@RequestMapping("")
	public ModelAndView getDashboard(ModelAndView theModel) {
		
		List<CampaignGetCampaigns> campaignHistory = campaignService.getCampaigns(null);
		
		theModel.setViewName("Fundraising/index"); 
		theModel.addObject("campaignHistory", campaignHistory);
		
		return theModel;
	}
	
	// Donor mappings
	@GetMapping("/Donor")
	public ModelAndView donorList(ModelAndView theModel) {
		
		List<LookupList> stateList = lookupListService.getLookupList("All", "States");
		List<LookupList> namePrefix = lookupListService.getLookupList("Fundraising", "NamePrefix");
		
		theModel.setViewName("Fundraising/donor");
		theModel.addObject("stateList", stateList);
		theModel.addObject("namePrefix", namePrefix);
		
		return theModel;
	}
	
	@PostMapping("/GetDonors")
	@ResponseBody
	public List<Donor> getDonors(Donor donor) {
		
		return donorService.getDonors(donor);
	}
	
	@GetMapping("/GetDonor")
	@ResponseBody
	public Donor getDonor(int donorId) {
		
		return donorService.getDonor(donorId);
	}
	
	@PostMapping("/SaveDonor")
	@ResponseBody
	public void saveDonor(@ModelAttribute("donorDemographicsForm") Donor donor) {
		
		donorService.saveDonor(donor);
	}
	
	@PostMapping("/DeleteDonor")
	@ResponseBody
	public void deleteDonor(int donorId) {
		
		donorService.deleteDonor(donorId);
	}
	
	// Donor comment mappings
	@GetMapping("/GetDonorComments")
	@ResponseBody
	public List<DonorComment> getDonorComments(int donorId) {
		
		return donorService.getDonorComments(donorId);
	}
	
	@PostMapping("/SaveDonorComment")
	@ResponseBody
	public void saveDonorComment(int donorId, String donorComment) {
		
		donorService.saveDonorComment(donorId, donorComment);
	}
	
	@PostMapping("/DeleteDonorComment")
	@ResponseBody
	public void deleteDonorComment(int donorCommentId) {
		
		donorService.deleteDonorComment(donorCommentId);
	}
	
	// Campaign mappings
	@GetMapping("/Campaigns")
	public ModelAndView campaignList(ModelAndView theModel) {
		
		List<CampaignGetCampaigns> campaigns = campaignService.getCampaigns(null);
		
		theModel.setViewName("Fundraising/campaign");
		theModel.addObject("campaigns", campaigns);
		
		return theModel;
	}
	
	@GetMapping("/GetCampaigns")
	@ResponseBody
	public List<CampaignGetCampaigns> campaignDetails(@RequestParam(value = "campaignId", required = false) Integer campaignId) {

		return campaignService.getCampaigns(campaignId);
	}
	
	@PostMapping("/SaveCampaign")
	@ResponseBody
	public void saveCampaign(@ModelAttribute("campaignForm") CampaignGetCampaigns campaign) {
		
		campaignService.saveCampaign(campaign);
	}
	
	@PostMapping("/DeleteCampaign")
	@ResponseBody
	public void deleteCampaign(@ModelAttribute("campaignForm") CampaignGetCampaigns campaign) {
		
		campaignService.deleteCampaign(campaign);
	}
	
	@PostMapping("/SetCurrentCampaign")
	@ResponseBody
	public void currentCampaign(ModelMap modelMap, @RequestParam("campaignId") String campaignId) {
		
		modelMap.put("currentCampaign", campaignId);
	}
	
	@RequestMapping("/ClearSessionVariables")
	@ResponseBody
	public String clearCurrentCampaign(ModelMap modelMap) {
		
		modelMap.put("currentCampaign", "");
		
		return "Session variables cleared...";
	}

	// Donation mappings
	@GetMapping("/Donation")
	public ModelAndView donation(ModelAndView theModel) {
		
		List<CampaignGetCampaigns> campaignList = campaignService.getCampaigns(null);
		
		List<LookupList> stateList = lookupListService.getLookupList("All", "States");
		List<LookupList> namePrefix = lookupListService.getLookupList("Fundraising", "NamePrefix");
		
		theModel.addObject("campaignList", campaignList);
		theModel.addObject("stateList", stateList);
		theModel.addObject("namePrefix", namePrefix);
		theModel.setViewName("Fundraising/donation");
		
		return theModel;
	}

	@RequestMapping("/GetDonations")
	@ResponseBody
	public List<DonationGetDonations> getDonations(DonationGetDonations donations) {
		
		return donationService.getDonations(donations);
	}

	@PostMapping("/SaveDonation")
	@ResponseBody
	public void saveDonation(DonationSaveDonation donation) {
		
		donationService.saveDonation(donation);
	}
	
	// Mailing mappings
	@RequestMapping("/Mailing")
	public ModelAndView mailing(ModelAndView theModel) {
		
		List<CampaignGetCampaigns> campaignList = campaignService.getCampaigns(null);
		
		theModel.setViewName("Fundraising/mailing");
		theModel.addObject("campaignList", campaignList);
		
		return theModel;
	}
	
	@GetMapping("/Mailing/CreateMailingFile")
	public void createMailingFile(HttpServletResponse response, String mailingType, Integer campaignId) throws Exception{
		
		Date date = new Date();
		
		DateFormat dateFormat = new SimpleDateFormat("yyyymmddhhmmss");
		
		String dateString = dateFormat.format(date);
		
		String fileName = mailingType + "_MailingList_" + dateString + ".csv";
		
		response.setContentType("text/csv");
		response.setHeader(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=\"" + fileName + "\"");
		
		StatefulBeanToCsv<MailingGetMailingList> writer = new StatefulBeanToCsvBuilder<MailingGetMailingList>(response.getWriter())
                .withQuotechar('\"')
                .withSeparator(CSVWriter.DEFAULT_SEPARATOR)
                .withOrderedResults(true)
                .build();

        writer.write(mailingService.createMailingListCSV(mailingType, campaignId));
		
	}
}
