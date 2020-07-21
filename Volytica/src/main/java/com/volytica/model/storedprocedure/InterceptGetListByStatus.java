package com.volytica.model.storedprocedure;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "InterceptGetListByStatus")
public class InterceptGetListByStatus {

	@Id
	@Column(name = "InterceptID")
	private Integer interceptId;
	
	@Column(name = "ALSProvider")
	private String alsProvider;
	
	@Column(name = "PatientName")
	private String patientName;
	
	@Column(name = "InterceptDate")
	private Date interceptDate;
	
	@Column(name = "ExternalSourceID")
	private String externalSourceID;

	public Integer getInterceptId() {
		return interceptId;
	}

	public String getAlsProvider() {
		return alsProvider;
	}

	public void setAlsProvider(String alsProvider) {
		this.alsProvider = alsProvider;
	}

	public void setInterceptId(Integer interceptId) {
		this.interceptId = interceptId;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getInterceptDate() {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy");
		String date = simpleDateFormat.format(interceptDate);
		
		return date;
	}

	public void setInterceptDate(Date interceptDate) {
		this.interceptDate = interceptDate;
	}

	public String getExternalSourceID() {
		return externalSourceID;
	}

	public void setExternalSourceID(String externalSourceID) {
		this.externalSourceID = externalSourceID;
	}
	
	
}
