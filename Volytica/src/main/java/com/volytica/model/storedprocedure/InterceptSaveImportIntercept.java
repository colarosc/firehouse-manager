package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "InterceptSaveInterceptImport")
public class InterceptSaveImportIntercept {

	@Id
	@Column(name = "InterceptID")
	private int interceptId;
	
	@Column(name = "ReturnCode")
	private int returnCode;
	
	@Column(name = "ReturnMessage")
	private String returnMessage;
	
	@Transient
	private String alsProvider;
	
	@Transient
	private String interceptDate;
	
	@Transient
	private String patientName;
	
	@Transient
	private String charge;
	
	@Transient
	private String externalSourceId;
	
	@Transient
	private String username;

	public int getInterceptId() {
		return interceptId;
	}

	public void setInterceptId(int interceptId) {
		this.interceptId = interceptId;
	}

	public int getReturnCode() {
		return returnCode;
	}

	public void setReturnCode(int returnCode) {
		this.returnCode = returnCode;
	}

	public String getReturnMessage() {
		return returnMessage;
	}

	public void setReturnMessage(String returnMessage) {
		this.returnMessage = returnMessage;
	}

	public String getAlsProvider() {
		return alsProvider;
	}

	public void setAlsProvider(String alsProvider) {
		this.alsProvider = alsProvider;
	}

	public String getInterceptDate() {
		return interceptDate;
	}

	public void setInterceptDate(String interceptDate) {
		
		this.interceptDate = interceptDate;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getCharge() {
		return charge;
	}

	public void setCharge(String charge) {
		this.charge = charge;
	}

	public String getExternalSourceId() {
		return externalSourceId;
	}

	public void setExternalSourceId(String externalSourceId) {
		this.externalSourceId = externalSourceId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
}
