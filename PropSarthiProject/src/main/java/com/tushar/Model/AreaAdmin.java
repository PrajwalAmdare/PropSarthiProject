package com.tushar.Model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;

import com.tushar.enumClasses.IsActive;

@Entity
public class AreaAdmin {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;
	
	private String email;
	@NotNull(message = "Mobile No can't be null")
	 @Column(unique = true)
	private String mobile;
	private String mobileAlt;
	private String username;
	private String password;
	private IsActive isActive;
	private Date createAt;
	private Date updateAt;
	private String createdBy;
	private String updatedBy;
	
	private String area;
	private String fcmToken;
	private String letestOtp;
	
	private String industryFocus;//commercial/Rental/Residential
	private String propertyFocus;//Appart,ment/Plot/Reseal
	
	private String aadharCardPhoto;
	private String reraCertificationPhoto;
	private String photo;
	
	private String stateName;
	private String districtName;

	
	@Transient
	private String status;
	
	@Column(unique = true)
	private String amId;
	
	@OneToMany(mappedBy = "areaAdmin",cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.LAZY)
	private List<PropertySite> propertySites = new ArrayList<>();

	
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

	public String getAmId() {
		return amId;
	}

	public void setAmId(String amId) {
		this.amId = amId;
	}

	public AreaAdmin() {
		super();
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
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

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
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


	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	
	public List<PropertySite> getPropertySites() {
		return propertySites;
	}

	public void setPropertySites(List<PropertySite> propertySites) {
		this.propertySites = propertySites;
	}

	public AreaAdmin(int id, String name, @NotNull(message = "Email can't be null") String email, String mobile,
			String mobileAlt, @NotNull(message = "Username can't be null") String username,
			@NotNull(message = "Password ID can't be null") String password, IsActive isActive, Date createAt,
			Date updateAt, String createdBy, String updatedBy, String area, String fcmToken, String letestOtp,
			String industryFocus, String propertyFocus, String aadharCardPhoto, String reraCertificationPhoto,
			String photo, String status) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.mobileAlt = mobileAlt;
		this.username = username;
		this.password = password;
		this.isActive = isActive;
		this.createAt = createAt;
		this.updateAt = updateAt;
		this.createdBy = createdBy;
		this.updatedBy = updatedBy;
		this.area = area;
		this.fcmToken = fcmToken;
		this.letestOtp = letestOtp;
		this.industryFocus = industryFocus;
		this.propertyFocus = propertyFocus;
		this.aadharCardPhoto = aadharCardPhoto;
		this.reraCertificationPhoto = reraCertificationPhoto;
		this.photo = photo;
		this.status = status;
	}

	@Override
	public String toString() {
		return "AreaAdmin [id=" + id + ", name=" + name + ", email=" + email + ", mobile=" + mobile + ", mobileAlt="
				+ mobileAlt + ", username=" + username + ", password=" + password + ", isActive=" + isActive
				+ ", createAt=" + createAt + ", updateAt=" + updateAt + ", area=" + area + ", fcmToken=" + fcmToken
				+ ", letestOtp=" + letestOtp + ", industryFocus=" + industryFocus + ", propertyFocus=" + propertyFocus
				+ ", aadharCardPhoto=" + aadharCardPhoto + ", reraCertificationPhoto=" + reraCertificationPhoto
				+ ", photo=" + photo + ", status=" + status + "]";
	}




}
