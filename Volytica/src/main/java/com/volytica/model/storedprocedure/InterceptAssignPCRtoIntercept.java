package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "InterceptAssignPCRtoIntercept")
public class InterceptAssignPCRtoIntercept {
	
	@Id
	@Column(name  = "InterceptID")
	private Integer interceptId;
	
	@Column(name  = "PCRID")
	private Integer pcrId;
	
	@Column(name  = "ReturnCode")
	private Integer returnCode;
	
	@Column(name  = "ReturnMessage")
	private String returnMessage;

	public Integer getInterceptId() {
		return interceptId;
	}

	public void setInterceptId(Integer interceptId) {
		this.interceptId = interceptId;
	}

	public Integer getPcrId() {
		return pcrId;
	}

	public void setPcrId(Integer pcrId) {
		this.pcrId = pcrId;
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
