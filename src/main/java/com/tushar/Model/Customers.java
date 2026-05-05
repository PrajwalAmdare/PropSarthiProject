package com.tushar.Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.validation.constraints.NotNull;

import com.tushar.enumClasses.IsActive;
@Entity
public class Customers implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;
	private String adrs;
	private String email;
	@NotNull(message = "Mobile No can't be null")
	 @Column(unique = true)
	private String mobile;
	private String password;
	
	private IsActive isActive;
	private Date createAt;
	private Date updateAt;
	private String createdBy;
	private String updatedBy;
	
	private String fcmToken;
	private String letestOtp;
	
	@Column(name = "cId", length = 50)
    private String cId;
	
	@OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
	private List<Inquiry> inquiries = new ArrayList<>();

	
	 @ManyToMany
	    @JoinTable(
	        name = "customer_favorite_properties",
	        joinColumns = @JoinColumn(name = "customer_id"),
	        inverseJoinColumns = @JoinColumn(name = "property_id")
	    )
	    private List<PropertySite> favoriteProperties = new ArrayList<>();

	    public List<PropertySite> getFavoriteProperties() {
	        return favoriteProperties;
	    }

	    public void setFavoriteProperties(List<PropertySite> favoriteProperties) {
	        this.favoriteProperties = favoriteProperties;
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
	public String getcId() {
		return cId;
	}
	public void setcId(String cId) {
		this.cId = cId;
	}

}
