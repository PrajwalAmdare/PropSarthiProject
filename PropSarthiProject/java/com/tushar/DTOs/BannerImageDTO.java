package com.tushar.DTOs;

import org.springframework.beans.BeanUtils;

import com.tushar.Model.AreaAdmin;
import com.tushar.Model.BannerImages;

public class BannerImageDTO {
	private long id;
	private String bannerImages;
	private String basePath;
	
	 // Modified fromEntity() method to copy properties and set basePath
    public static BannerImageDTO fromEntity(BannerImages entity, String basePath) {
    	BannerImageDTO dto = new BannerImageDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setBasePath(basePath);
        return dto;
    }

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getBannerImages() {
		return bannerImages;
	}

	public void setBannerImages(String bannerImages) {
		this.bannerImages = bannerImages;
	}

	public String getBasePath() {
		return basePath;
	}

	public void setBasePath(String basePath) {
		this.basePath = basePath;
	}
	
	
}
