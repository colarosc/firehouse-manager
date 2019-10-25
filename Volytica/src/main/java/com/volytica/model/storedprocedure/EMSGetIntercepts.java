package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMSGetIntercepts")
public class EMSGetIntercepts {

	@Id
	@Column(name = "InterceptID")
	private int interceptId;
	
}
