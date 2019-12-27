package com.volytica.fundraising.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.MailingGetMailingList;

@Service
public interface MailingService {

	public List<MailingGetMailingList> createMailingListCSV(String mailingType, Integer campaignId);
}
