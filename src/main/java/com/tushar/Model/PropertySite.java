package com.tushar.Model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import com.tushar.enumClasses.IsActive;

@Entity
public class PropertySite{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String title;
	private String price;
	private String location;
	private String lat;
	private String longi;
	private String area;//for area agent and customer
	private String propertyType;
	private String bhkConfiguration;
	private String furnishingStatus;
	private String constructionStatus;
	private String amenities;
	
	private String noOfPropertyUnits;
	
	private String ageOfProperty;
	private String waterSource;
	private IsActive powerBackup;
	private String priceRange;
	private IsActive allIncluivePrice;
	private IsActive priceNegotable;
	private IsActive taxAndGovChargesExcluded;
	private String carpetArea;//Sq.Ft
	private String builtupArea;//Sq.Ft
	private String superBuiltupArea;//Sq.Ft
	private String noOfBedrooms;//1-10
	private String noOfBathroom;//1-10
	private String titnoOfBalconies;//0-10
	private String coveredParking;
	private String openParking;
	private String totalFloorInBuilding;
	private String propertyLocatedOnFloor;
	private String ownershipType;
	
	private IsActive loanFacilityAvailable;
	private String googleMapLocation;
	private String nearbyLandmark;
	private String distanceToNearestPublicTransport;
	
	
	private String description;
	private String keyHighlight;
	private String propertySpecifiction;
	private String amentitiesSection;
	private String additionalFeature;
	
	private String reraQrCode;//photo
	private String brochurePdf;//single document upload using multipart
	@ElementCollection
	private List<String> photos;//upto 40 documents upload using multipart
	
	private String videoLink;
	
	private String propertyStatus;

	
	private IsActive isActive;
	private Date createAt;
	private Date updateAt;
	private String createdBy;
	private String updatedBy;
	
	private String stateName;    
	private String districtName; 

	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "area_admin_id", nullable = false) // FK column
	private AreaAdmin areaAdmin;

	@OneToMany(mappedBy = "property", cascade = CascadeType.ALL)
	private List<Inquiry> inquiries = new ArrayList<>();
	
	
	
	
	public String getPropertyStatus() {
		return propertyStatus;
	}
	public void setPropertyStatus(String propertyStatus) {
		this.propertyStatus = propertyStatus;
	}
	public String getVideoLink() {
		return videoLink;
	}
	public void setVideoLink(String videoLink) {
		this.videoLink = videoLink;
	}
	public String getNoOfPropertyUnits() {
		return noOfPropertyUnits;
	}
	public void setNoOfPropertyUnits(String noOfPropertyUnits) {
		this.noOfPropertyUnits = noOfPropertyUnits;
	}
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getLat() {
		return lat;
	}

	public void setLat(String lat) {
		this.lat = lat;
	}

	public String getLongi() {
		return longi;
	}

	public void setLongi(String longi) {
		this.longi = longi;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getPropertyType() {
		return propertyType;
	}

	public void setPropertyType(String propertyType) {
		this.propertyType = propertyType;
	}

	public String getBhkConfiguration() {
		return bhkConfiguration;
	}

	public void setBhkConfiguration(String bhkConfiguration) {
		this.bhkConfiguration = bhkConfiguration;
	}

	public String getFurnishingStatus() {
		return furnishingStatus;
	}

	public void setFurnishingStatus(String furnishingStatus) {
		this.furnishingStatus = furnishingStatus;
	}

	public String getConstructionStatus() {
		return constructionStatus;
	}

	public void setConstructionStatus(String constructionStatus) {
		this.constructionStatus = constructionStatus;
	}

	public String getAmenities() {
		return amenities;
	}

	public void setAmenities(String amenities) {
		this.amenities = amenities;
	}

	public String getAgeOfProperty() {
		return ageOfProperty;
	}

	public void setAgeOfProperty(String ageOfProperty) {
		this.ageOfProperty = ageOfProperty;
	}

	public String getWaterSource() {
		return waterSource;
	}

	public void setWaterSource(String waterSource) {
		this.waterSource = waterSource;
	}

	public IsActive getPowerBackup() {
		return powerBackup;
	}

	public void setPowerBackup(IsActive powerBackup) {
		this.powerBackup = powerBackup;
	}

	public String getPriceRange() {
		return priceRange;
	}

	public void setPriceRange(String priceRange) {
		this.priceRange = priceRange;
	}

	public IsActive getAllIncluivePrice() {
		return allIncluivePrice;
	}

	public void setAllIncluivePrice(IsActive allIncluivePrice) {
		this.allIncluivePrice = allIncluivePrice;
	}

	public IsActive getPriceNegotable() {
		return priceNegotable;
	}

	public void setPriceNegotable(IsActive priceNegotable) {
		this.priceNegotable = priceNegotable;
	}

	public IsActive getTaxAndGovChargesExcluded() {
		return taxAndGovChargesExcluded;
	}

	public void setTaxAndGovChargesExcluded(IsActive taxAndGovChargesExcluded) {
		this.taxAndGovChargesExcluded = taxAndGovChargesExcluded;
	}

	public String getCarpetArea() {
		return carpetArea;
	}

	public void setCarpetArea(String carpetArea) {
		this.carpetArea = carpetArea;
	}

	public String getBuiltupArea() {
		return builtupArea;
	}

	public void setBuiltupArea(String builtupArea) {
		this.builtupArea = builtupArea;
	}

	public String getSuperBuiltupArea() {
		return superBuiltupArea;
	}

	public void setSuperBuiltupArea(String superBuiltupArea) {
		this.superBuiltupArea = superBuiltupArea;
	}

	public String getNoOfBedrooms() {
		return noOfBedrooms;
	}

	public void setNoOfBedrooms(String noOfBedrooms) {
		this.noOfBedrooms = noOfBedrooms;
	}

	public String getNoOfBathroom() {
		return noOfBathroom;
	}

	public void setNoOfBathroom(String noOfBathroom) {
		this.noOfBathroom = noOfBathroom;
	}

	public String getTitnoOfBalconies() {
		return titnoOfBalconies;
	}

	public void setTitnoOfBalconies(String titnoOfBalconies) {
		this.titnoOfBalconies = titnoOfBalconies;
	}

	public String getCoveredParking() {
		return coveredParking;
	}

	public void setCoveredParking(String coveredParking) {
		this.coveredParking = coveredParking;
	}

	public String getOpenParking() {
		return openParking;
	}

	public void setOpenParking(String openParking) {
		this.openParking = openParking;
	}

	public String getTotalFloorInBuilding() {
		return totalFloorInBuilding;
	}

	public void setTotalFloorInBuilding(String totalFloorInBuilding) {
		this.totalFloorInBuilding = totalFloorInBuilding;
	}

	public String getPropertyLocatedOnFloor() {
		return propertyLocatedOnFloor;
	}

	public void setPropertyLocatedOnFloor(String propertyLocatedOnFloor) {
		this.propertyLocatedOnFloor = propertyLocatedOnFloor;
	}

	public String getOwnershipType() {
		return ownershipType;
	}

	public void setOwnershipType(String ownershipType) {
		this.ownershipType = ownershipType;
	}

	public IsActive getLoanFacilityAvailable() {
		return loanFacilityAvailable;
	}

	public void setLoanFacilityAvailable(IsActive loanFacilityAvailable) {
		this.loanFacilityAvailable = loanFacilityAvailable;
	}

	public String getGoogleMapLocation() {
		return googleMapLocation;
	}

	public void setGoogleMapLocation(String googleMapLocation) {
		this.googleMapLocation = googleMapLocation;
	}

	public String getNearbyLandmark() {
		return nearbyLandmark;
	}

	public void setNearbyLandmark(String nearbyLandmark) {
		this.nearbyLandmark = nearbyLandmark;
	}

	public String getDistanceToNearestPublicTransport() {
		return distanceToNearestPublicTransport;
	}

	public void setDistanceToNearestPublicTransport(String distanceToNearestPublicTransport) {
		this.distanceToNearestPublicTransport = distanceToNearestPublicTransport;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getKeyHighlight() {
		return keyHighlight;
	}

	public void setKeyHighlight(String keyHighlight) {
		this.keyHighlight = keyHighlight;
	}

	public String getPropertySpecifiction() {
		return propertySpecifiction;
	}

	public void setPropertySpecifiction(String propertySpecifiction) {
		this.propertySpecifiction = propertySpecifiction;
	}

	public String getAmentitiesSection() {
		return amentitiesSection;
	}

	public void setAmentitiesSection(String amentitiesSection) {
		this.amentitiesSection = amentitiesSection;
	}

	public String getAdditionalFeature() {
		return additionalFeature;
	}

	public void setAdditionalFeature(String additionalFeature) {
		this.additionalFeature = additionalFeature;
	}

	public String getReraQrCode() {
		return reraQrCode;
	}

	public void setReraQrCode(String reraQrCode) {
		this.reraQrCode = reraQrCode;
	}

	public String getBrochurePdf() {
		return brochurePdf;
	}

	public void setBrochurePdf(String brochurePdf) {
		this.brochurePdf = brochurePdf;
	}

	public List<String> getPhotos() {
		return photos;
	}

	public void setPhotos(List<String> photos) {
		this.photos = photos;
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

	public AreaAdmin getAreaAdmin() {
		return areaAdmin;
	}

	public void setAreaAdmin(AreaAdmin areaAdmin) {
		this.areaAdmin = areaAdmin;
	}

	public List<Inquiry> getInquiries() {
		return inquiries;
	}

	public void setInquiries(List<Inquiry> inquiries) {
		this.inquiries = inquiries;
	}

	@Override
	public String toString() {
		return "PropertySite [id=" + id + ", title=" + title + ", price=" + price + ", location=" + location + ", lat="
				+ lat + ", longi=" + longi + ", area=" + area + ", propertyType=" + propertyType + ", bhkConfiguration="
				+ bhkConfiguration + ", furnishingStatus=" + furnishingStatus + ", constructionStatus="
				+ constructionStatus + ", amenities=" + amenities + ", ageOfProperty=" + ageOfProperty
				+ ", waterSource=" + waterSource + ", powerBackup=" + powerBackup + ", priceRange=" + priceRange
				+ ", allIncluivePrice=" + allIncluivePrice + ", priceNegotable=" + priceNegotable
				+ ", taxAndGovChargesExcluded=" + taxAndGovChargesExcluded + ", carpetArea=" + carpetArea
				+ ", builtupArea=" + builtupArea + ", superBuiltupArea=" + superBuiltupArea + ", noOfBedrooms="
				+ noOfBedrooms + ", noOfBathroom=" + noOfBathroom + ", titnoOfBalconies=" + titnoOfBalconies
				+ ", coveredParking=" + coveredParking + ", openParking=" + openParking + ", totalFloorInBuilding="
				+ totalFloorInBuilding + ", propertyLocatedOnFloor=" + propertyLocatedOnFloor + ", ownershipType="
				+ ownershipType + ", loanFacilityAvailable=" + loanFacilityAvailable + ", googleMapLocation="
				+ googleMapLocation + ", nearbyLandmark=" + nearbyLandmark + ", distanceToNearestPublicTransport="
				+ distanceToNearestPublicTransport + ", description=" + description + ", keyHighlight=" + keyHighlight
				+ ", propertySpecifiction=" + propertySpecifiction + ", amentitiesSection=" + amentitiesSection
				+ ", additionalFeature=" + additionalFeature + ", reraQrCode=" + reraQrCode + ", brochurePdf="
				+ brochurePdf + ", photos=" + photos + ", isActive=" + isActive + ", createAt=" + createAt
				+ ", updateAt=" + updateAt + ", createdBy=" + createdBy + ", updatedBy=" + updatedBy + ", stateName="
				+ stateName + ", districtName=" + districtName + ", areaAdmin=" + areaAdmin + ", inquiries=" + inquiries
				+ ", getId()=" + getId() + ", getTitle()=" + getTitle() + ", getPrice()=" + getPrice()
				+ ", getLocation()=" + getLocation() + ", getLat()=" + getLat() + ", getLongi()=" + getLongi()
				+ ", getArea()=" + getArea() + ", getPropertyType()=" + getPropertyType() + ", getBhkConfiguration()="
				+ getBhkConfiguration() + ", getFurnishingStatus()=" + getFurnishingStatus()
				+ ", getConstructionStatus()=" + getConstructionStatus() + ", getAmenities()=" + getAmenities()
				+ ", getAgeOfProperty()=" + getAgeOfProperty() + ", getWaterSource()=" + getWaterSource()
				+ ", getPowerBackup()=" + getPowerBackup() + ", getPriceRange()=" + getPriceRange()
				+ ", getAllIncluivePrice()=" + getAllIncluivePrice() + ", getPriceNegotable()=" + getPriceNegotable()
				+ ", getTaxAndGovChargesExcluded()=" + getTaxAndGovChargesExcluded() + ", getCarpetArea()="
				+ getCarpetArea() + ", getBuiltupArea()=" + getBuiltupArea() + ", getSuperBuiltupArea()="
				+ getSuperBuiltupArea() + ", getNoOfBedrooms()=" + getNoOfBedrooms() + ", getNoOfBathroom()="
				+ getNoOfBathroom() + ", getTitnoOfBalconies()=" + getTitnoOfBalconies() + ", getCoveredParking()="
				+ getCoveredParking() + ", getOpenParking()=" + getOpenParking() + ", getTotalFloorInBuilding()="
				+ getTotalFloorInBuilding() + ", getPropertyLocatedOnFloor()=" + getPropertyLocatedOnFloor()
				+ ", getOwnershipType()=" + getOwnershipType() + ", getLoanFacilityAvailable()="
				+ getLoanFacilityAvailable() + ", getGoogleMapLocation()=" + getGoogleMapLocation()
				+ ", getNearbyLandmark()=" + getNearbyLandmark() + ", getDistanceToNearestPublicTransport()="
				+ getDistanceToNearestPublicTransport() + ", getDescription()=" + getDescription()
				+ ", getKeyHighlight()=" + getKeyHighlight() + ", getPropertySpecifiction()="
				+ getPropertySpecifiction() + ", getAmentitiesSection()=" + getAmentitiesSection()
				+ ", getAdditionalFeature()=" + getAdditionalFeature() + ", getReraQrCode()=" + getReraQrCode()
				+ ", getBrochurePdf()=" + getBrochurePdf() + ", getPhotos()=" + getPhotos() + ", getIsActive()="
				+ getIsActive() + ", getCreateAt()=" + getCreateAt() + ", getUpdateAt()=" + getUpdateAt()
				+ ", getCreatedBy()=" + getCreatedBy() + ", getUpdatedBy()=" + getUpdatedBy() + ", getStateName()="
				+ getStateName() + ", getDistrictName()=" + getDistrictName() + ", getAreaAdmin()=" + getAreaAdmin()
				+ ", getInquiries()=" + getInquiries() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}

	
}
