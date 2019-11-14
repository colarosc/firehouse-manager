package com.volytica.fundraising.service;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.volytica.model.storedprocedure.MailingCreateMailingList;

public class MailingServiceImpl implements MailingService {

	@Override
	@Transactional
	public List<MailingCreateMailingList> createMailingListCSV(String mailingType, int campaignId) {
		
		return null;
	}

}
