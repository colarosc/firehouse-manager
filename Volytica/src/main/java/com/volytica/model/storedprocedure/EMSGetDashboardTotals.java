package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMSGetTotals")
public class EMSGetDashboardTotals {

	@Id
	@Column(name = "DashboardID")
	private int dashboardId;
	
	@Column(name = "Missing")
	private int missing;
	
	@Column(name = "Incomplete")
	private int incomplete;
	
	@Column(name = "Billed")
	private int billed;
	
	@Column(name = "OutstandingBalance")
	private double outstandingBalance;
	
	@Column(name = "CollectedLast30Days")
	private int collectedLast30Days;
	
	@Column(name = "AverageCollectionTIme")
	private int averageCollectionTIme;
	
	@Column(name = "CollectedYTD")
	private int collectedYtd;
	
	@Column(name = "InterceptPaidYTD")
	private int interceptPaidYtd;
	
	@Column(name = "InterceptBalance")
	private int interceptBalance;

	public int getDashboardId() {
		return dashboardId;
	}

	public void setDashboardId(int dashboardId) {
		this.dashboardId = dashboardId;
	}

	public int getMissing() {
		return missing;
	}

	public void setMissing(int missing) {
		this.missing = missing;
	}

	public int getIncomplete() {
		return incomplete;
	}

	public void setIncomplete(int incomplete) {
		this.incomplete = incomplete;
	}

	public int getBilled() {
		return billed;
	}

	public void setBilled(int billed) {
		this.billed = billed;
	}

	public double getOutstandingBalance() {
		return outstandingBalance;
	}

	public void setOutstandingBalance(double outstandingBalance) {
		this.outstandingBalance = outstandingBalance;
	}

	public int getCollectedLast30Days() {
		return collectedLast30Days;
	}

	public void setCollectedLast30Days(int collectedLast30Days) {
		this.collectedLast30Days = collectedLast30Days;
	}

	public int getAverageCollectionTIme() {
		return averageCollectionTIme;
	}

	public void setAverageCollectionTIme(int averageCollectionTIme) {
		this.averageCollectionTIme = averageCollectionTIme;
	}

	public int getCollectedYtd() {
		return collectedYtd;
	}

	public void setCollectedYtd(int collectedYtd) {
		this.collectedYtd = collectedYtd;
	}

	public int getInterceptPaidYtd() {
		return interceptPaidYtd;
	}

	public void setInterceptPaidYtd(int interceptPaidYtd) {
		this.interceptPaidYtd = interceptPaidYtd;
	}

	public int getInterceptBalance() {
		return interceptBalance;
	}

	public void setInterceptBalance(int interceptBalance) {
		this.interceptBalance = interceptBalance;
	}
}
