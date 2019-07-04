package com.volytica.fundraising.service;

import com.volytica.findraising.model.Address;

public interface AddressService {

		public Address getAddress(int addressId, int donorId);
		
}
