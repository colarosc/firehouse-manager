package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMSGetTotals")
public class EMSGetDashboardTotals {

	@Id
	@Column
	private String noneString;
}
