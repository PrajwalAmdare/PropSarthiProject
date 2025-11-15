package com.tushar.DTOs;

import java.util.List;
import java.util.stream.Collectors;

import com.tushar.Model.Customers;

public class CustomerDTO {
    private String cId;
    private String name;
    private String adrs;
    private String email;
    private String mobile;
    private String fcmToken;
    private List<Long> favoritePropertyIds;

    // ✅ Static converter method
    public static CustomerDTO fromEntity(Customers customer) {
        CustomerDTO dto = new CustomerDTO();
        dto.setcId(customer.getcId());
        dto.setName(customer.getName());
        dto.setAdrs(customer.getAdrs());
        dto.setEmail(customer.getEmail());
        dto.setMobile(customer.getMobile());
        dto.setFcmToken(customer.getFcmToken());

        if (customer.getFavoriteProperties() != null) {
            dto.setFavoritePropertyIds(
                customer.getFavoriteProperties().stream()
                        .map(property -> property.getId())
                        .collect(Collectors.toList())
            );
        }

        return dto;
    }

	public String getcId() {
		return cId;
	}

	public void setcId(String cId) {
		this.cId = cId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAdrs() {
		return adrs;
	}

	public void setAdrs(String adrs) {
		this.adrs = adrs;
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

	public String getFcmToken() {
		return fcmToken;
	}

	public void setFcmToken(String fcmToken) {
		this.fcmToken = fcmToken;
	}

	public List<Long> getFavoritePropertyIds() {
		return favoritePropertyIds;
	}

	public void setFavoritePropertyIds(List<Long> favoritePropertyIds) {
		this.favoritePropertyIds = favoritePropertyIds;
	}

   
}
