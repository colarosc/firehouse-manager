package com.volytica.fundraising.service;

import com.volytica.entities.Address;

public interface AddressService {

		public Address getAddress(int addressId, int donorId);
		
}
