package com.volytica.fundraising.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.MailingCreateMailingList;

@Service
public interface MailingService {

	public List<MailingCreateMailingList> createMailingListCSV(String mailingType, int campaignId);
}
