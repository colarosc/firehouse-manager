package com.volytica.model.storedprocedure;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Donor")
public class Donor {
	
	@Id
	@Column(name = "DonorID")
	private String donorId;
	
	@Column(name = "DisplayName")
	private String displayName;

	@Column(name = "Prefix")
	private String prefix;
	
	@Column(name = "FirstName")
	private String firstName;
	
	@Column(name = "MiddleInitial")
	private String middleInitial;
	
	@Column(name = "LastName")
	private String lastName;
	
	@Column(name = "Suffix")
	private String otherSuffix;
	
	@Column(name = "OtherPrefix")
	private String otherPrefix;
	
	@Column(name = "OtherFirstName")
	private String otherFirstName;
	
	@Column(name = "OtherMiddleInitial")
	private String otherMiddleInitial;
	
	@Column(name = "OtherLastName")
	private String otherLastName;
	
	@Column(name = "OtherSuffix")
	private String suffix;

	@Column(name = "PhoneNumber")
	private String phoneNumber;
	
	@Column(name = "Address1")
	private String address1;
	
	@Column(name = "Address2")
	private String address2;
	
	@Column(name = "City")
	private String city;
	
	@Column(name = "State")
	private String state;
	
	@Column(name = "ZipCode")
	private String zipCode;
	
	@Column(name = "CoverageArea")
	private String coverageArea;

	@Column(name = "DonorType")
	private String donorType;

	@Column(name = "NoMailer")
	private String noMailer;

	@Column(name = "DoNotMail")
	private String doNotMail;

	@Column(name = "BusinessName")
	private String businessName;

	@Column(name = "IsMember")
	private String isMember;

	@Column(name = "UnknownDonor")
	private String unknownDonor;

	@Column(name = "IsDeleted")
	private String isDeleted;

	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private Date created;
	
	@Column(name = "UpdatedBy")
	private String updatedBy;
	
	@Column(name = "Updated")
	private Date updated;
	
	public Donor() {
		
	}

	public String getDonorId() {
		return donorId;
	}

	public void setDonorId(String donorId) {
		this.donorId = donorId;
	}
	
	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleInitial() {
		return middleInitial;
	}

	public void setMiddleInitial(String middleInitial) {
		this.middleInitial = middleInitial;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getSuffix() {
		return suffix;
	}

	public void setSuffix(String suffix) {
		this.suffix = suffix;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getDonorType() {
		return donorType;
	}

	public void setDonorType(String donorType) {
		this.donorType = donorType;
	}

	public String getNoMailer() {
		return noMailer;
	}

	public void setNoMailer(String noMailer) {
		this.noMailer = noMailer;
	}

	public String getDoNotMail() {
		return doNotMail;
	}

	public void setDoNotMail(String doNotMail) {
		this.doNotMail = doNotMail;
	}

	public String getBusinessName() {
		return businessName;
	}

	public void setBusinessName(String businessName) {
		this.businessName = businessName;
	}

	public String getIsMember() {
		return isMember;
	}

	public void setIsMember(String isMember) {
		this.isMember = isMember;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getUnknownDonor() {
		return unknownDonor;
	}

	public void setUnknownDonor(String unknownDonor) {
		this.unknownDonor = unknownDonor;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreated() {
		
		if (created != null) {
		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy HH:mm");
		return sdf.format(created);
		} else {
			return null;
		}
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getUpdated() {
		
		if (created != null) {
			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy HH:mm");
		return sdf.format(updated);
		} else {
			return null;
		}
	}

	public void setUpdated(Date updated) {
		this.updated = updated;
	}
	
	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	public String getCoverageArea() {
		return coverageArea;
	}

	public void setCoverageArea(String coverageArea) {
		this.coverageArea = coverageArea;
	}

	public String getOtherSuffix() {
		return otherSuffix;
	}

	public void setOtherSuffix(String otherSuffix) {
		this.otherSuffix = otherSuffix;
	}

	public String getOtherPrefix() {
		return otherPrefix;
	}

	public void setOtherPrefix(String otherPrefix) {
		this.otherPrefix = otherPrefix;
	}

	public String getOtherFirstName() {
		return otherFirstName;
	}

	public void setOtherFirstName(String otherFirstName) {
		this.otherFirstName = otherFirstName;
	}

	public String getOtherMiddleInitial() {
		return otherMiddleInitial;
	}

	public void setOtherMiddleInitial(String otherMiddleInitial) {
		this.otherMiddleInitial = otherMiddleInitial;
	}

	public String getOtherLastName() {
		return otherLastName;
	}

	public void setOtherLastName(String otherLastName) {
		this.otherLastName = otherLastName;
	}
	
}
