package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "InterceptUnassignPCRFromIntercept")
public class InterceptUnassignPCRFromIntercept {

	@Id
	@Column(name = "InterceptID")
	private Integer interceptId;
	
	@Column(name = "ReturnCode")
	private Integer returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;

	public Integer getInterceptId() {
		return interceptId;
	}

	public void setInterceptId(Integer interceptId) {
		this.interceptId = interceptId;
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
