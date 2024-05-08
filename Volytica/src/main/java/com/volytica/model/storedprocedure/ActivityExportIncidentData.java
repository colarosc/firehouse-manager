package com.volytica.model.storedprocedure;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.volytica.util.service.FormatValue;

@Entity
@Table(name = "ActivityExportIncidentData")
public class ActivityExportIncidentData {

	@Id
	@Column(name = "ActivityID")
	private Integer activityId;
	
	@Column(name = "StationID")
	@Transient
	private Integer stationId;
	
	@Column(name = "ActivityDateTime")
	private Date activityDateTime;
	
	@Column(name = "ActivityDate")
	private Date activityDate;
	
	@Column(name = "ActivityTime")
	private String activityTime;
	
	@Column(name = "ActivityYear")
	private Integer activityYear;
	
	@Column(name = "ActivityMonth")
	private Integer activityMonth;
	
	@Column(name = "ActivityDay")
	private Integer activityDay;
	
	@Column(name = "ActivityHour")
	private Integer activityHour;
	
	@Column(name = "ActivityMinute")
	private Integer activityMinute;
	
	@Column(name = "FirehouseManagerActivityType")
	private String firehouseManagerActivityType;
	
	@Column(name = "HasFireIncident")
	private String hasFireIncident;
	
	@Column(name = "HasEMSIncident")
	private String hasEmsIncident;
	
	@Column(name = "FireIncidentNumber")
	private String fireIncidentNumber;
	
	@Column(name = "EMSIncidentNumber")
	private String emsIncidentNumber;
	
	@Column(name = "IncidentLocation")
	private String incidentLocation;
	
	@Column(name = "City")
	private String city;
	
	@Column(name = "EMSOutcome")
	private String emsOutcome;
	
	@Column(name = "EMSDestination")
	private String emsDestination;
	
	@Column(name = "EMSALS")
	private String emsAls;
	
	@Column(name = "NumberOfResponders")
	private Integer numberOfResponders;

	@Override
	public String toString() {
		return "ActivityExportIncidentData [activityId=" + activityId + ", stationId=" + stationId
				+ ", activityDateTime=" + activityDateTime + ", activityDate=" + activityDate + ", activityTime="
				+ activityTime + ", activityYear=" + activityYear + ", activityMonth=" + activityMonth
				+ ", activityDay=" + activityDay + ", activityHour=" + activityHour + ", activityMinute="
				+ activityMinute + ", firehouseManagerActivityType=" + firehouseManagerActivityType
				+ ", hasFireIncident=" + hasFireIncident + ", hasEmsIncident=" + hasEmsIncident
				+ ", fireIncidentNumber=" + fireIncidentNumber + ", emsIncidentNumber=" + emsIncidentNumber
				+ ", incidentLocation=" + incidentLocation + ", city=" + city + ", emsOutcome=" + emsOutcome
				+ ", emsDestination=" + emsDestination + ", emsAls=" + emsAls + ", numberOfResponders="
				+ numberOfResponders + "]";
	}

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public Integer getStationId() {
		return stationId;
	}

	public void setStationId(Integer stationId) {
		this.stationId = stationId;
	}

	public String getActivityDateTime() {
		return FormatValue.formatDate(activityDateTime, "MM/dd/yyyy HH:mm:ss");
	}

	public void setActivityDateTime(Date activityDateTime) {
		this.activityDateTime = activityDateTime;
	}

	public String getActivityDate() {
		return FormatValue.formatDate(activityDate, "MM/dd/yyyy");
	}

	public void setActivityDate(Date activityDate) {
		this.activityDate = activityDate;
	}

	public String getActivityTime() {
		return activityTime;
	}

	public void setActivityTime(String activityTime) {
		this.activityTime = activityTime;
	}

	public Integer getActivityYear() {
		return activityYear;
	}

	public void setActivityYear(Integer activityYear) {
		this.activityYear = activityYear;
	}

	public Integer getActivityMonth() {
		return activityMonth;
	}

	public void setActivityMonth(Integer activityMonth) {
		this.activityMonth = activityMonth;
	}

	public Integer getActivityDay() {
		return activityDay;
	}

	public void setActivityDay(Integer activityDay) {
		this.activityDay = activityDay;
	}

	public Integer getActivityHour() {
		return activityHour;
	}

	public void setActivityHour(Integer activityHour) {
		this.activityHour = activityHour;
	}

	public Integer getActivityMinute() {
		return activityMinute;
	}

	public void setActivityMinute(Integer activityMinute) {
		this.activityMinute = activityMinute;
	}

	public String getFirehouseManagerActivityType() {
		return firehouseManagerActivityType;
	}

	public void setFirehouseManagerActivityType(String firehouseManagerActivityType) {
		this.firehouseManagerActivityType = firehouseManagerActivityType;
	}

	public String getHasFireIncident() {
		return hasFireIncident;
	}

	public void setHasFireIncident(String hasFireIncident) {
		this.hasFireIncident = hasFireIncident;
	}

	public String getHasEmsIncident() {
		return hasEmsIncident;
	}

	public void setHasEmsIncident(String hasEmsIncident) {
		this.hasEmsIncident = hasEmsIncident;
	}

	public String getFireIncidentNumber() {
		return fireIncidentNumber;
	}

	public void setFireIncidentNumber(String fireIncidentNumber) {
		this.fireIncidentNumber = fireIncidentNumber;
	}

	public String getEmsIncidentNumber() {
		return emsIncidentNumber;
	}

	public void setEmsIncidentNumber(String emsIncidentNumber) {
		this.emsIncidentNumber = emsIncidentNumber;
	}

	public String getIncidentLocation() {
		return incidentLocation;
	}

	public void setIncidentLocation(String incidentLocation) {
		this.incidentLocation = incidentLocation;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getEmsOutcome() {
		return emsOutcome;
	}

	public void setEmsOutcome(String emsOutcome) {
		this.emsOutcome = emsOutcome;
	}

	public String getEmsDestination() {
		return emsDestination;
	}

	public void setEmsDestination(String emsDestination) {
		this.emsDestination = emsDestination;
	}

	public String getEmsAls() {
		return emsAls;
	}

	public void setEmsAls(String emsAls) {
		this.emsAls = emsAls;
	}

	public Integer getNumberOfResponders() {
		return numberOfResponders;
	}

	public void setNumberOfResponders(Integer numberOfResponders) {
		this.numberOfResponders = numberOfResponders;
	}
}
