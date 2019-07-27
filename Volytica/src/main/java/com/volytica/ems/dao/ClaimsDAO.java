package com.volytica.ems.dao;

import java.util.List;

import com.volytica.model.storedprocedure.ClaimsTable;

public interface ClaimsDAO {

		public List<ClaimsTable> getClaims();
}
