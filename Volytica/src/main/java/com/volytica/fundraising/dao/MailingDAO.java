package com.volytica.fundraising.dao;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.MailingGetMailingList;

@Service
public interface MailingDAO {
	public List<MailingGetMailingList> getMailingList(String mailingType, Integer campaignId);
}
