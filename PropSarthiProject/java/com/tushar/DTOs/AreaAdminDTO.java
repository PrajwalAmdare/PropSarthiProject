package com.tushar.DTOs;

import org.springframework.beans.BeanUtils;

import com.tushar.Model.AreaAdmin;
import com.tushar.enumClasses.IsActive;

public class AreaAdminDTO {
    private long id;
    private String name;
    private String email;
    private String mobile;
    private String mobileAlt;
    private String area;
    private String industryFocus;
    private String propertyFocus;
    private String aadharCardPhoto;           // just filename
    private String reraCertificationPhoto;    // just filename
    private String photo;                      // just filename
    private String amId;
    private IsActive isActive;
    private String basePath;                   // base URL
    private String stateName;
    private String districtName;


    // Modified fromEntity() method to copy properties and set basePath
    public static AreaAdminDTO fromEntity(AreaAdmin entity, String basePath) {
        AreaAdminDTO dto = new AreaAdminDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setBasePath(basePath);
        return dto;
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

	public String getAmId() {
		return amId;
	}

	public void setAmId(String amId) {
		this.amId = amId;
	}

	public String getBasePath() {
		return basePath;
	}

	public void setBasePath(String basePath) {
		this.basePath = basePath;
	}

	public IsActive getIsActive() {
		return isActive;
	}

	public void setIsActive(IsActive isActive) {
		this.isActive = isActive;
	}
    
    
}
