package com.tushar.Model;

import javax.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Inquiry implements Serializable{
	
	private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    // Additional fields for inquiry form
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
    
    
    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "cId")
    private Customers customer;

    @ManyToOne
    @JoinColumn(name = "property_id")
    private PropertySite property;

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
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

    public Customers getCustomer() {
        return customer;
    }

    public void setCustomer(Customers customer) {
        this.customer = customer;
    }

    public PropertySite getProperty() {
        return property;
    }

    public void setProperty(PropertySite property) {
        this.property = property;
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

	public boolean isLeadFlag() {
		return leadFlag;
	}

	public void setLeadFlag(boolean leadFlag) {
		this.leadFlag = leadFlag;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
    
}
