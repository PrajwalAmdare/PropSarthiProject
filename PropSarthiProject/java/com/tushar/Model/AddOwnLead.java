package com.tushar.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import com.tushar.enumClasses.LeadStatus;

@Entity
public class AddOwnLead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
    private boolean leadFlag;
    private LocalDateTime createAt;

    private String name;
    private String adrs;
    private String email;
    private String mobile;

    private String propertyName;
    private String propertyAddress;
    
    private String leadType;
    private LeadStatus status;

    private String addedByCpId; // agentUser
    private String addedByAmId; // areaAdmin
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
	public boolean isLeadFlag() {
		return leadFlag;
	}
	public void setLeadFlag(boolean leadFlag) {
		this.leadFlag = leadFlag;
	}
	public LocalDateTime getCreateAt() {
		return createAt;
	}
	public void setCreateAt(LocalDateTime createAt) {
		this.createAt = createAt;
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
	public String getPropertyName() {
		return propertyName;
	}
	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}
	public String getPropertyAddress() {
		return propertyAddress;
	}
	public void setPropertyAddress(String propertyAddress) {
		this.propertyAddress = propertyAddress;
	}
	public String getAddedByCpId() {
		return addedByCpId;
	}
	public void setAddedByCpId(String addedByCpId) {
		this.addedByCpId = addedByCpId;
	}
	public String getAddedByAmId() {
		return addedByAmId;
	}
	public void setAddedByAmId(String addedByAmId) {
		this.addedByAmId = addedByAmId;
	}
	public String getLeadType() {
		return leadType;
	}
	public void setLeadType(String leadType) {
		this.leadType = leadType;
	}
	public LeadStatus getStatus() {
		return status;
	}
	public void setStatus(LeadStatus status) {
		this.status = status;
	}

   
}
