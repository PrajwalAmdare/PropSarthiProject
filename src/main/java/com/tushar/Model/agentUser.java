package com.tushar.Model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotNull;

import com.tushar.enumClasses.IsActive;

@Entity
public class agentUser {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;
	private String email;
	
	@NotNull(message = "Mobile No can't be null")
	@Column(unique = true)
	private String mobile;
	private String mobileAlt;
	private String password;
	private IsActive isActive;
	private Date createAt;
	private Date updateAt;
	private String createdBy;
	private String updatedBy;

	private String area;
	private String subArea; // ✅ Newly added field

	private String fcmToken;
	private String letestOtp;

	private String industryFocus;
	private String propertyFocus;

	private String aadharCardPhoto;
	private String panCardPhoto;
	private String reraCertificationPhoto;
	private String photo;
	
	private String stateName;
	private String districtName;


	// Getters and Setters
	
	@Column(unique = true)
	private String cpId;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}
	
	public String getStateName() {
	    return stateName;
	}

	public void setStateName(String stateName) {
	    this.stateName = stateName;
	}

	public String getDistrictName() {
	    return districtName;
	}

	public void setDistrictName(String districtName) {
	    this.districtName = districtName;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getMobileAlt() {
		return mobileAlt;
	}

	public void setMobileAlt(String mobileAlt) {
		this.mobileAlt = mobileAlt;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public IsActive getIsActive() {
		return isActive;
	}

	public void setIsActive(IsActive isActive) {
		this.isActive = isActive;
	}

	public Date getCreateAt() {
		return createAt;
	}

	public void setCreateAt(Date createAt) {
		this.createAt = createAt;
	}

	public Date getUpdateAt() {
		return updateAt;
	}

	public void setUpdateAt(Date updateAt) {
		this.updateAt = updateAt;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getSubArea() {
		return subArea;
	}

	public void setSubArea(String subArea) {
		this.subArea = subArea;
	}

	public String getFcmToken() {
		return fcmToken;
	}

	public void setFcmToken(String fcmToken) {
		this.fcmToken = fcmToken;
	}

	public String getLetestOtp() {
		return letestOtp;
	}

	public void setLetestOtp(String letestOtp) {
		this.letestOtp = letestOtp;
	}

	public String getIndustryFocus() {
		return industryFocus;
	}

	public void setIndustryFocus(String industryFocus) {
		this.industryFocus = industryFocus;
	}

	public String getPropertyFocus() {
		return propertyFocus;
	}

	public void setPropertyFocus(String propertyFocus) {
		this.propertyFocus = propertyFocus;
	}

	public String getAadharCardPhoto() {
		return aadharCardPhoto;
	}

	public void setAadharCardPhoto(String aadharCardPhoto) {
		this.aadharCardPhoto = aadharCardPhoto;
	}

	public String getPanCardPhoto() {
		return panCardPhoto;
	}

	public void setPanCardPhoto(String panCardPhoto) {
		this.panCardPhoto = panCardPhoto;
	}

	public String getReraCertificationPhoto() {
		return reraCertificationPhoto;
	}

	public void setReraCertificationPhoto(String reraCertificationPhoto) {
		this.reraCertificationPhoto = reraCertificationPhoto;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public String getCpId() {
		return cpId;
	}

	public void setCpId(String cpId) {
		this.cpId = cpId;
	}
	
}
