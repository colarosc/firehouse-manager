package com.volytica.findraising.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "DonorComment")
public class DonorComment {
	
	@Id
	@Column(name = "DonorCommentID")
	private int donorCommentId;
	
	@Column(name = "DonorID")
	private int donorId;

	@Column(name = "Comment")
	private String comment;

	@Column(name = "IsDeleted")
	private int isDeleted;
	
	@Column(name = "CreatedBy")
	private String createdBy;
	
	@Column(name = "Created")
	private String created;
	
	@Column(name = "UpdatedBy")
	private String updatedBy;

	@Column(name = "Updated")
	private String updated;
	
	public DonorComment() {
		
	}

	public int getDonorCommentId() {
		return donorCommentId;
	}

	public void setDonorCommentId(int donorCommentId) {
		this.donorCommentId = donorCommentId;
	}

	public int getDonorId() {
		return donorId;
	}

	public void setDonorId(int donorId) {
		this.donorId = donorId;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public int getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(int isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreated() {
		return created;
	}

	public void setCreated(String created) {
		this.created = created;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getUpdated() {
		return updated;
	}

	public void setUpdated(String updated) {
		this.updated = updated;
	}

}
