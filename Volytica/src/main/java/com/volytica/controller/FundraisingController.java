package com.volytica.controller;

import java.util.List;

import org.hibernate.SQLQuery.RootReturn;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;

import com.volytica.entities.Campaign;
import com.volytica.entities.Donation;
import com.volytica.entities.Donor;
import com.volytica.entities.DonorComment;
import com.volytica.entities.LookupList;
import com.volytica.fundraising.model.CurrentCampaign;
import com.volytica.fundraising.service.CampaignService;
import com.volytica.fundraising.service.DonationService;
import com.volytica.fundraising.service.DonorService;
import com.volytica.util.service.LookupListService;

@Controller
@SessionAttributes("currentCampaign")
@RequestMapping("/Fundraising")
public class FundraisingController {

	@Autowired
	private DonorService donorService;
	
	@Autowired
	private CampaignService campaignService;
	
	@Autowired
	private DonationService donationService;
	
	@Autowired
	private LookupListService lookupListService;
	
	// Fundraising home
	@RequestMapping("")
	public ModelAndView getDashboard(ModelAndView theModel) {
		
		List<Campaign> campaignHistory = campaignService.getCampaigns();
		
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
		
		List<Campaign> campaigns = campaignService.getCampaigns();
		
		theModel.setViewName("Fundraising/campaign");
		theModel.addObject("campaigns", campaigns);
		
		return theModel;
	}
	
	@GetMapping("/GetCampaign")
	@ResponseBody
	public Campaign campaignDetail(int campaignId) {

		return campaignService.getCampaign(campaignId);
	}
	
	@GetMapping("/GetCampaigns")
	@ResponseBody
	public List<Campaign> campaignDetails() {

		return campaignService.getCampaigns();
	}
	
	@PostMapping("/SaveCampaign")
	@ResponseBody
	public void saveCampaign(@ModelAttribute("campaignForm") Campaign campaign) {
		
		campaignService.saveCampaign(campaign);
	}
	
	@PostMapping("/DeleteCampaign")
	@ResponseBody
	public void deleteCampaign(@ModelAttribute("campaignForm") Campaign campaign) {
		
		campaignService.deleteCampaign(campaign);
	}
	
	@PostMapping("/SetCurrentCampaign")
	@ResponseBody
	public void currentCampaign(ModelMap modelMap, @RequestParam("campaignId") String campaignId) {
		
		modelMap.put("currentCampaign", campaignId);
	}
	
	@GetMapping("/GetCurrentCampaignDetail")
	@ResponseBody
	public CurrentCampaign getCurrentCampainDetail(@RequestParam("campaignId") int campaignId) {
		
		return campaignService.getCampaignDetail(campaignId);
	}
	
	// Donation mappings
	@GetMapping("/Donation")
	public ModelAndView Donation(ModelAndView theModel) {
		
		List<Campaign> campaignList = campaignService.getCampaigns();
		
		theModel.addObject("campaignList", campaignList);
		theModel.setViewName("Fundraising/donation");
		
		return theModel;
	}
	
	@GetMapping("GetDonationHistory")
	@ResponseBody
	public List<Donation> getDonationHistory(int donorId) {
		
		return donationService.getDonationHistory(donorId);
	}
	
	@GetMapping("GetDonations")
	@ResponseBody
	public List<Donation> getDonations(String startDate, String endDate, int campaignId) {
		
		return donationService.getDonations(startDate, endDate, campaignId);
	}
	
	
}
