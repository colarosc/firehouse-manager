package com.volytica.fundraising.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.findraising.model.Address;
import com.volytica.fundraising.dao.AddressDAO;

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
