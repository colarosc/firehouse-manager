package com.volytica.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.EMSGetClaims;

@Service
public interface ClaimsService {
	public List<EMSGetClaims> getClaims(String PCRID, String BillingCompanyId);
}
