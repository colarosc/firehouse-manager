package com.volytica.fundraising.dao;

import org.springframework.stereotype.Service;

import com.volytica.entities.Address;

@Service
public interface AddressDAO {

	Address getAddress(int addressId, int donorId);

}
