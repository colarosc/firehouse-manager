package com.volytica.fundraising.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.fundraising.dao.AddressDAO;
import com.volytica.model.storedprocedure.Address;

@Service
public class AddressServiceImpl implements AddressService {
	
	@Autowired 
	private AddressDAO addressDAO;
	
	@Override
	@Transactional
	public Address getAddress(int addressId, int donorId) {
		
		return addressDAO.getAddress(addressId, donorId);
	}
}
