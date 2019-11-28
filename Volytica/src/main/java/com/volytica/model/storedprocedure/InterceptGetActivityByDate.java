package com.volytica.model.storedprocedure;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "InterceptGetActivityByDate")
public class InterceptGetActivityByDate {

		@Id
		@Column(name = "PCRID")
		private Integer pcrId;
		
		@Column(name = "EMSIncidentNumber")
		private String emsIncidentNumber;
		
		@Column(name = "IncidentDate")
		private Date incidentDate;
		
		@Column(name = "PatientName")
		private String patientName;
		
		@Column(name = "ExternalSourceID")
		private String externalSourceId;
		
		@Column(name = "ALS")
		private String als;
		
		@Column(name = "BillingLevel")
		private String billingLevel;
		
		@Column(name = "IsAssigned")
		private Integer isAssigned;

		@Column(name = "IsLocked")
		private Integer isLocked;
		
		@Column(name = "GrossCharge")
		private Double grossCharge;

		public Integer getPcrId() {
			return pcrId;
		}

		public void setPcrId(Integer pcrId) {
			this.pcrId = pcrId;
		}

		public String getEmsIncidentNumber() {
			return emsIncidentNumber;
		}

		public void setEmsIncidentNumber(String emsIncidentNumber) {
			this.emsIncidentNumber = emsIncidentNumber;
		}

		public String getIncidentDate() {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy");
			String date = simpleDateFormat.format(incidentDate);
			
			return date;
		}

		public void setIncidentDate(Date incidentDate) {
			this.incidentDate = incidentDate;
		}

		public String getPatientName() {
			return patientName;
		}

		public void setPatientName(String patientName) {
			this.patientName = patientName;
		}

		public String getExternalSourceId() {
			return externalSourceId;
		}

		public void setExternalSourceId(String externalSourceId) {
			this.externalSourceId = externalSourceId;
		}

		public String getAls() {
			return als;
		}

		public void setAls(String als) {
			this.als = als;
		}

		public String getBillingLevel() {
			return billingLevel;
		}

		public void setBillingLevel(String billingLevel) {
			this.billingLevel = billingLevel;
		}

		public Integer getIsAssigned() {
			return isAssigned;
		}

		public void setIsAssigned(Integer isAssigned) {
			this.isAssigned = isAssigned;
		}

		public Integer getIsLocked() {
			return isLocked;
		}

		public void setIsLocked(Integer isLocked) {
			this.isLocked = isLocked;
		}

		public String getGrossCharge() {
			NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
			String formatted = nf.format(grossCharge);
			
			return formatted;
		}

		public void setGrossCharge(Double grossCharge) {
			this.grossCharge = grossCharge;
		}
}
