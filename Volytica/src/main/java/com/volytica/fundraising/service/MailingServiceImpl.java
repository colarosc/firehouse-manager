package com.volytica.fundraising.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.fundraising.dao.MailingDAO;
import com.volytica.model.storedprocedure.MailingGetMailingList;

@Repository
public class MailingServiceImpl implements MailingService {

	@Autowired
	private MailingDAO mailingDAO;
	
	@Override
	@Transactional
	public List<MailingGetMailingList> createMailingListCSV(String mailingType, Integer campaignId) {
		
		return mailingDAO.getMailingList(mailingType, campaignId);
	}

}
