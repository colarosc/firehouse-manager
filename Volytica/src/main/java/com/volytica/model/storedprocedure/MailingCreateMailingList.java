package com.volytica.model.storedprocedure;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MailingList")
public class MailingCreateMailingList {
	
	@Id
	@Column(name = "DonorID")
	public int donorId;
	
	@Column(name = "BusinessName")
	public String businessName;
	
	@Column(name = "Prefix")
	public String prefix;
	
	@Column(name = "FirstName")
	public String firstName;
	
	@Column(name = "MiddleInitial")
	public String middleInitial;
	
	@Column(name = "LastName")
	public String lastName;
	
	@Column(name = "Suffix")
	public String suffix;
	
	@Column(name = "OtherPrefix")
	public String otherPrefix;
	
	@Column(name = "OtherFirstName")
	public String otherFirstName;
	
	@Column(name = "OtherMiddleInitial")
	public String otherMiddleInitial;
	
	@Column(name = "OtherLastName")
	public String otherLastName;
	
	@Column(name = "OtherSuffix")
	public String otherSuffix;
	
	@Column(name = "PhoneNumber")
	public String phoneNumber;
	
	@Column(name = "Address1")
	public String address1;
	
	@Column(name = "Address2")
	public String address2;
	
	@Column(name = "City")
	public String city;
	
	@Column(name = "State")
	public String state;
	
	@Column(name = "ZipCode")
	public String zipCode;

	public int getDonorId() {
		return donorId;
	}

	public void setDonorId(int donorId) {
		this.donorId = donorId;
	}

	public String getBusinessName() {
		return businessName;
	}

	public void setBusinessName(String businessName) {
		this.businessName = businessName;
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

	public String getOtherSuffix() {
		return otherSuffix;
	}

	public void setOtherSuffix(String otherSuffix) {
		this.otherSuffix = otherSuffix;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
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
}
