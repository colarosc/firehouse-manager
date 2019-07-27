package com.volytica.fundraising.dao;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.Address;

@Service
public interface AddressDAO {

	Address getAddress(int addressId, int donorId);

}
