package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Id;

public class GenericWriteReturn {

	@Id
	@Column(name = "ID")
	private Integer id;
	
	@Column(name = "ReturnCode")
	private Integer returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getReturnCode() {
		return returnCode;
	}

	public void setReturnCode(Integer returnCode) {
		this.returnCode = returnCode;
	}

	public String getReturnMessage() {
		return returnMessage;
	}

	public void setReturnMessage(String returnMessage) {
		this.returnMessage = returnMessage;
	}
}
