package com.tushar.DTOs;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.tushar.Model.Inquiry;

public class InquiryDTO {
    private Long id;
    private String category;
    private String categoryType;
    private String minBudget;
    private String maxBudget;
    private String areaPreference;
    private String possessionStauts;
    private String loanRequired;
    private String bhkSize;
    private LocalDate inquiryDate;
    private LocalDateTime createAt;
    
    private PropertySiteDTO property;

    private CustomerDTO customer;

    // ✅ Static converter method
    public static InquiryDTO fromEntity(Inquiry inquiry) {
        InquiryDTO dto = new InquiryDTO();
        dto.setId(inquiry.getId());
        dto.setCategory(inquiry.getCategory());
        dto.setCategoryType(inquiry.getCategoryType());
        dto.setMinBudget(inquiry.getMinBudget());
        dto.setMaxBudget(inquiry.getMaxBudget());
        dto.setAreaPreference(inquiry.getAreaPreference());
        dto.setPossessionStauts(inquiry.getPossessionStauts());
        dto.setLoanRequired(inquiry.getLoanRequired());
        dto.setBhkSize(inquiry.getBhkSize());
        dto.setInquiryDate(inquiry.getInquiryDate());
        dto.setCreateAt(inquiry.getCreateAt());

        if (inquiry.getCustomer() != null) {
            dto.setCustomer(CustomerDTO.fromEntity(inquiry.getCustomer()));
        }
        
        if (inquiry.getProperty() != null) {
            dto.setProperty(PropertySiteDTO.fromEntity(inquiry.getProperty()));
        }

        return dto;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getCategoryType() {
		return categoryType;
	}

	public void setCategoryType(String categoryType) {
		this.categoryType = categoryType;
	}

	public String getMinBudget() {
		return minBudget;
	}

	public void setMinBudget(String minBudget) {
		this.minBudget = minBudget;
	}

	public String getMaxBudget() {
		return maxBudget;
	}

	public void setMaxBudget(String maxBudget) {
		this.maxBudget = maxBudget;
	}

	public String getAreaPreference() {
		return areaPreference;
	}

	public void setAreaPreference(String areaPreference) {
		this.areaPreference = areaPreference;
	}

	public String getPossessionStauts() {
		return possessionStauts;
	}

	public void setPossessionStauts(String possessionStauts) {
		this.possessionStauts = possessionStauts;
	}

	public String getLoanRequired() {
		return loanRequired;
	}

	public void setLoanRequired(String loanRequired) {
		this.loanRequired = loanRequired;
	}

	public String getBhkSize() {
		return bhkSize;
	}

	public void setBhkSize(String bhkSize) {
		this.bhkSize = bhkSize;
	}

	public LocalDate getInquiryDate() {
		return inquiryDate;
	}

	public void setInquiryDate(LocalDate inquiryDate) {
		this.inquiryDate = inquiryDate;
	}

	public LocalDateTime getCreateAt() {
		return createAt;
	}

	public void setCreateAt(LocalDateTime createAt) {
		this.createAt = createAt;
	}

	public CustomerDTO getCustomer() {
		return customer;
	}

	public void setCustomer(CustomerDTO customer) {
		this.customer = customer;
	}

	public PropertySiteDTO getProperty() {
		return property;
	}

	public void setProperty(PropertySiteDTO property) {
		this.property = property;
	}

   
}
