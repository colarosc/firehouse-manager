package com.volytica.fundraising.service;

import com.volytica.model.storedprocedure.Address;

public interface AddressService {

		public Address getAddress(int addressId, int donorId);
		
}
