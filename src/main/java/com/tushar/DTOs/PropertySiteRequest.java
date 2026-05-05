package com.tushar.DTOs;

import com.tushar.enumClasses.IsActive;
                    // Lombok
public class PropertySiteRequest {

    private String title;
    private String price;
    private String location;
    private String lat;
    private String longi;
    private String area;
    
    private String noOfPropertyUnits;

    private String propertyType;
    private String bhkConfiguration;
    private String furnishingStatus;
    private String constructionStatus;
    private String amenities;

    private String ageOfProperty;
    private String waterSource;
    private IsActive powerBackup;
    private String priceRange;

    private IsActive allIncluivePrice;          // expect Y / N
    private IsActive priceNegotable;             // expect Y / N
    private IsActive taxAndGovChargesExcluded;   // expect Y / N

    private String carpetArea;
    private String builtupArea;
    private String superBuiltupArea;
    private String noOfBedrooms;
    private String noOfBathroom;
    private String titnoOfBalconies;
    private String coveredParking;
    private String openParking;
    private String totalFloorInBuilding;
    private String propertyLocatedOnFloor;
    private String ownershipType;

    private IsActive loanFacilityAvailable;      // expect Y / N
    private String googleMapLocation;
    private String nearbyLandmark;
    private String distanceToNearestPublicTransport;
    
    private String stateName;    
	private String districtName;

    private String description;
    private String keyHighlight;
    private String propertySpecifiction;
    private String amentitiesSection;
    private String additionalFeature;
    
    private String videoLink;
    
    private String propertyStatus;
    
       
    
    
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
	public IsActive getPowerBackup() {
		return powerBackup;
	}
	public void setPowerBackup(IsActive powerBackup) {
		this.powerBackup = powerBackup;
	}
	
}

