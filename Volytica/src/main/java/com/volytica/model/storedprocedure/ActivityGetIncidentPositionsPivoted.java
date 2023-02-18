package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ActivityGetIncidentPositionsPivoted")
public class ActivityGetIncidentPositionsPivoted {

	@Id
	@Column(name = "AssignmentID")
	private int assignmentId;
	
	@Column(name = "AssignmentName")
	private String assignmentName ;
	
	@Column(name = "AssignmentAbbreviation")
	private String assignmentAbbreviation;
	
	@Column(name = "IsApparatus")
	private int isApparatus;
	
	@Column(name = "DisplayOrder")
	private int displayOrder;
	
	@Column(name = "PositionName1")
	private String positionName1;
	
	@Column(name = "PositionAbbrevitation1")
	private String positionAbbreviation1;

	@Column(name = "StaffName1")
	private String staffName1;
	
	@Column(name = "PositionName2")
	private String positionName2;
	
	@Column(name = "PositionAbbrevitation2")
	private String positionAbbreviation2;

	@Column(name = "StaffName2")
	private String staffName2;
	
	@Column(name = "PositionName3")
	private String positionName3;
	
	@Column(name = "PositionAbbrevitation3")
	private String positionAbbreviation3;

	@Column(name = "StaffName3")
	private String staffName3;
	
	@Column(name = "PositionName4")
	private String positionName4;
	
	@Column(name = "PositionAbbrevitation4")
	private String positionAbbreviation4;

	@Column(name = "StaffName4")
	private String staffName4;
	
	@Column(name = "PositionName5")
	private String positionName5;
	
	@Column(name = "PositionAbbrevitation5")
	private String positionAbbreviation5;

	@Column(name = "StaffName5")
	private String staffName5;
	
	@Column(name = "PositionName6")
	private String positionName6;
	
	@Column(name = "PositionAbbrevitation6")
	private String positionAbbreviation6;

	@Column(name = "StaffName6")
	private String staffName6;
	
	@Column(name = "PositionName7")
	private String positionName7;
	
	@Column(name = "PositionAbbrevitation7")
	private String positionAbbreviation7;

	@Column(name = "StaffName7")
	private String staffName7;
	
	@Column(name = "PositionName8")
	private String positionName8;
	
	@Column(name = "PositionAbbrevitation8")
	private String positionAbbreviation8;

	@Column(name = "StaffName8")
	private String staffName8;
	
	@Column(name = "PositionName9")
	private String positionName9;
	
	@Column(name = "PositionAbbrevitation9")
	private String positionAbbreviation9;

	@Column(name = "StaffName9")
	private String staffName9;
	
	@Column(name = "PositionName10")
	private String positionName10;
	
	@Column(name = "PositionAbbrevitation10")
	private String positionAbbreviation10;

	@Column(name = "StaffName10")
	private String staffName10;
	
	@Column(name = "PositionName11")
	private String positionName11;
	
	@Column(name = "PositionAbbrevitation11")
	private String positionAbbreviation11;

	@Column(name = "StaffName11")
	private String staffName11;
	
	@Column(name = "PositionName12")
	private String positionName12;
	
	@Column(name = "PositionAbbrevitation12")
	private String positionAbbreviation12;

	@Column(name = "StaffName12")
	private String staffName12;
	
	@Column(name = "PositionName13")
	private String positionName13;
	
	@Column(name = "PositionAbbrevitation13")
	private String positionAbbreviation13;

	@Column(name = "StaffName13")
	private String staffName13;
	
	@Column(name = "PositionName14")
	private String positionName14;
	
	@Column(name = "PositionAbbrevitation14")
	private String positionAbbreviation14;

	@Column(name = "StaffName14")
	private String staffName14;
	
	@Column(name = "PositionName15")
	private String positionName15;
	
	@Column(name = "PositionAbbrevitation15")
	private String positionAbbreviation15;

	@Column(name = "StaffName15")
	private String staffName15;
	
	public ActivityGetIncidentPositionsPivoted() {
		
	}

	public int getAssignmentId() {
		return assignmentId;
	}

	public void setAssignmentId(int assignmentId) {
		this.assignmentId = assignmentId;
	}

	public String getAssignmentName() {
		return assignmentName;
	}

	public void setAssignmentName(String assignmentName) {
		this.assignmentName = assignmentName;
	}

	public String getAssignmentAbbreviation() {
		return assignmentAbbreviation;
	}

	public void setAssignmentAbbreviation(String assignmentAbbreviation) {
		this.assignmentAbbreviation = assignmentAbbreviation;
	}

	public int getIsApparatus() {
		return isApparatus;
	}

	public void setIsApparatus(int isApparatus) {
		this.isApparatus = isApparatus;
	}

	public int getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(int displayOrder) {
		this.displayOrder = displayOrder;
	}

	public String getPositionName1() {
		return positionName1;
	}

	public void setPositionName1(String positionName1) {
		this.positionName1 = positionName1;
	}

	public String getPositionAbbreviation1() {
		return positionAbbreviation1;
	}

	public void setPositionAbbreviation1(String positionAbbreviation1) {
		this.positionAbbreviation1 = positionAbbreviation1;
	}

	public String getStaffName1() {
		return staffName1;
	}

	public void setStaffName1(String staffName1) {
		this.staffName1 = staffName1;
	}

	public String getPositionName2() {
		return positionName2;
	}

	public void setPositionName2(String positionName2) {
		this.positionName2 = positionName2;
	}

	public String getPositionAbbreviation2() {
		return positionAbbreviation2;
	}

	public void setPositionAbbreviation2(String positionAbbreviation2) {
		this.positionAbbreviation2 = positionAbbreviation2;
	}

	public String getStaffName2() {
		return staffName2;
	}

	public void setStaffName2(String staffName2) {
		this.staffName2 = staffName2;
	}

	public String getPositionName3() {
		return positionName3;
	}

	public void setPositionName3(String positionName3) {
		this.positionName3 = positionName3;
	}

	public String getPositionAbbreviation3() {
		return positionAbbreviation3;
	}

	public void setPositionAbbreviation3(String positionAbbreviation3) {
		this.positionAbbreviation3 = positionAbbreviation3;
	}

	public String getStaffName3() {
		return staffName3;
	}

	public void setStaffName3(String staffName3) {
		this.staffName3 = staffName3;
	}

	public String getPositionName4() {
		return positionName4;
	}

	public void setPositionName4(String positionName4) {
		this.positionName4 = positionName4;
	}

	public String getPositionAbbreviation4() {
		return positionAbbreviation4;
	}

	public void setPositionAbbreviation4(String positionAbbreviation4) {
		this.positionAbbreviation4 = positionAbbreviation4;
	}

	public String getStaffName4() {
		return staffName4;
	}

	public void setStaffName4(String staffName4) {
		this.staffName4 = staffName4;
	}

	public String getPositionName5() {
		return positionName5;
	}

	public void setPositionName5(String positionName5) {
		this.positionName5 = positionName5;
	}

	public String getPositionAbbreviation5() {
		return positionAbbreviation5;
	}

	public void setPositionAbbreviation5(String positionAbbreviation5) {
		this.positionAbbreviation5 = positionAbbreviation5;
	}

	public String getStaffName5() {
		return staffName5;
	}

	public void setStaffName5(String staffName5) {
		this.staffName5 = staffName5;
	}

	public String getPositionName6() {
		return positionName6;
	}

	public void setPositionName6(String positionName6) {
		this.positionName6 = positionName6;
	}

	public String getPositionAbbreviation6() {
		return positionAbbreviation6;
	}

	public void setPositionAbbreviation6(String positionAbbreviation6) {
		this.positionAbbreviation6 = positionAbbreviation6;
	}

	public String getStaffName6() {
		return staffName6;
	}

	public void setStaffName6(String staffName6) {
		this.staffName6 = staffName6;
	}

	public String getPositionName7() {
		return positionName7;
	}

	public void setPositionName7(String positionName7) {
		this.positionName7 = positionName7;
	}

	public String getPositionAbbreviation7() {
		return positionAbbreviation7;
	}

	public void setPositionAbbreviation7(String positionAbbreviation7) {
		this.positionAbbreviation7 = positionAbbreviation7;
	}

	public String getStaffName7() {
		return staffName7;
	}

	public void setStaffName7(String staffName7) {
		this.staffName7 = staffName7;
	}

	public String getPositionName8() {
		return positionName8;
	}

	public void setPositionName8(String positionName8) {
		this.positionName8 = positionName8;
	}

	public String getPositionAbbreviation8() {
		return positionAbbreviation8;
	}

	public void setPositionAbbreviation8(String positionAbbreviation8) {
		this.positionAbbreviation8 = positionAbbreviation8;
	}

	public String getStaffName8() {
		return staffName8;
	}

	public void setStaffName8(String staffName8) {
		this.staffName8 = staffName8;
	}

	public String getPositionName9() {
		return positionName9;
	}

	public void setPositionName9(String positionName9) {
		this.positionName9 = positionName9;
	}

	public String getPositionAbbreviation9() {
		return positionAbbreviation9;
	}

	public void setPositionAbbreviation9(String positionAbbreviation9) {
		this.positionAbbreviation9 = positionAbbreviation9;
	}

	public String getStaffName9() {
		return staffName9;
	}

	public void setStaffName9(String staffName9) {
		this.staffName9 = staffName9;
	}

	public String getPositionName10() {
		return positionName10;
	}

	public void setPositionName10(String positionName10) {
		this.positionName10 = positionName10;
	}

	public String getPositionAbbreviation10() {
		return positionAbbreviation10;
	}

	public void setPositionAbbreviation10(String positionAbbreviation10) {
		this.positionAbbreviation10 = positionAbbreviation10;
	}

	public String getStaffName10() {
		return staffName10;
	}

	public void setStaffName10(String staffName10) {
		this.staffName10 = staffName10;
	}

	public String getPositionName11() {
		return positionName11;
	}

	public void setPositionName11(String positionName11) {
		this.positionName11 = positionName11;
	}

	public String getPositionAbbreviation11() {
		return positionAbbreviation11;
	}

	public void setPositionAbbreviation11(String positionAbbreviation11) {
		this.positionAbbreviation11 = positionAbbreviation11;
	}

	public String getStaffName11() {
		return staffName11;
	}

	public void setStaffName11(String staffName11) {
		this.staffName11 = staffName11;
	}

	public String getPositionName12() {
		return positionName12;
	}

	public void setPositionName12(String positionName12) {
		this.positionName12 = positionName12;
	}

	public String getPositionAbbreviation12() {
		return positionAbbreviation12;
	}

	public void setPositionAbbreviation12(String positionAbbreviation12) {
		this.positionAbbreviation12 = positionAbbreviation12;
	}

	public String getStaffName12() {
		return staffName12;
	}

	public void setStaffName12(String staffName12) {
		this.staffName12 = staffName12;
	}

	public String getPositionName13() {
		return positionName13;
	}

	public void setPositionName13(String positionName13) {
		this.positionName13 = positionName13;
	}

	public String getPositionAbbreviation13() {
		return positionAbbreviation13;
	}

	public void setPositionAbbreviation13(String positionAbbreviation13) {
		this.positionAbbreviation13 = positionAbbreviation13;
	}

	public String getStaffName13() {
		return staffName13;
	}

	public void setStaffName13(String staffName13) {
		this.staffName13 = staffName13;
	}

	public String getPositionName14() {
		return positionName14;
	}

	public void setPositionName14(String positionName14) {
		this.positionName14 = positionName14;
	}

	public String getPositionAbbreviation14() {
		return positionAbbreviation14;
	}

	public void setPositionAbbreviation14(String positionAbbreviation14) {
		this.positionAbbreviation14 = positionAbbreviation14;
	}

	public String getStaffName14() {
		return staffName14;
	}

	public void setStaffName14(String staffName14) {
		this.staffName14 = staffName14;
	}

	public String getPositionName15() {
		return positionName15;
	}

	public void setPositionName15(String positionName15) {
		this.positionName15 = positionName15;
	}

	public String getPositionAbbreviation15() {
		return positionAbbreviation15;
	}

	public void setPositionAbbreviation15(String positionAbbreviation15) {
		this.positionAbbreviation15 = positionAbbreviation15;
	}

	public String getStaffName15() {
		return staffName15;
	}

	public void setStaffName15(String staffName15) {
		this.staffName15 = staffName15;
	}
}
