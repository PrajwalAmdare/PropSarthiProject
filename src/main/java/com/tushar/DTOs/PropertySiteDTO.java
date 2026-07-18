package com.tushar.DTOs;

import java.util.List;

import org.springframework.beans.BeanUtils;

import com.tushar.Model.AreaAdmin;
import com.tushar.Model.PropertySite;
import com.tushar.enumClasses.IsActive;

public class PropertySiteDTO {
    private long id;
    private String title;
    private String price;
    private String location;
    private String lat;
    private String longi;
    private String area;
    private String propertyType;
    private String bhkConfiguration;
    private String furnishingStatus;
    private String constructionStatus;
    private String amenities;
    private String ageOfProperty;
    private String waterSource;
    private String powerBackup;
    private String priceRange;
    private String allIncluivePrice;
    private String priceNegotable;
    private String taxAndGovChargesExcluded;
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
    private String loanFacilityAvailable;
    private String googleMapLocation;
    private String nearbyLandmark;
    private String distanceToNearestPublicTransport;
    private String description;
    private String keyHighlight;
    private String propertySpecifiction;
    private String amentitiesSection;
    private String additionalFeature;
    private String reraQrCode;
    private String brochurePdf;
    private List<String> photos;
   
    private String videoLink;

    private IsActive isActive;
    private java.util.Date createAt;
    private java.util.Date updateAt;
    private String createdBy;
    private String updatedBy;
    private String areaAdminAmId;  
    private String stateName;    
	private String districtName;
	
	private String noOfPropertyUnits;
	
	private String propertyStatus;
	
	private String purpose;
	private String kind;
	private String project;
	private String houseNo;
	private String subLocality;
	private String pricePerSqFt;
	private String maintenanceMonthly;
	private String expectedRentalIncome;
	private String bookingAmount;
	private String annualDues;
	private String membershipCharge;
	private String expectedRent;
	private String electricityWaterExcluded;
	private String rentPricePerSqFt;
	private String maintenanceAmount;
	private String maintenancePeriod;
	private String bookingAmountRent;
	private String securityDeposit;
	private String securityDepositType;
	private String availabilityStatus;
	private String possessionBy;
	private String availableFrom;
	private String willingToRentTo;
	private String builderFloorType;
	private String bhkType;
	private String plotArea;
	private String otherRooms;
	private String highlights;
	private String openSides;
	private String ageOfPropertyYears;
	private String washroomFacility;
	private String furnishingFacility;
	private String liftFacility;
	private String parkingFacility;
	private String washroomType;
	private String shopParkingType;
	private String warehouseWashrooms;
	private String ownershipCoopSociety;
	private String approvedBy;
	private String isPreLeased;

    private String propertyName;
    private String aboutProperty;
    private String propertyAddress;
    private String state;
    private String district;
    private String taluka;
    private String village;
    private String latitude;
    private String longitude;
    private String totalPlotArea;
    private String reraNumber;
    private List<String> amenitiesList;
    private Double propertyPrice;
    private Double propertyDiscount;
    private String commissionType;
    private Double commissionValue;
    private String agentBenefits;
    private String reraStatus;
    private String pincode;
    private String possessionStatus;
    private String transactionType;
    private String furnishing;
    private String boundaryWall;
    private String gatedCommunity;
    private String constructionAge;
    private String facing;
    private String overlooking;
    private String priceNegotiable;
    private String khataNumber;
    private Boolean isOwnProject;
    private Integer numberOfPlots;
    private String layoutUrl;
    private String reraCertificateUrl;
    private String brochureUrl;

    // Getters and setters omitted for brevity (generate with IDE)
    
    public static PropertySiteDTO fromEntity(PropertySite entity) {
        PropertySiteDTO dto = new PropertySiteDTO();
        BeanUtils.copyProperties(entity, dto);
        if (entity.getAreaAdmin() != null) {
            dto.setAreaAdminAmId(entity.getAreaAdmin().getAmId());
        }
        return dto;
    }
    
    
 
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

	public String getPowerBackup() {
		return powerBackup;
	}

	public void setPowerBackup(String powerBackup) {
		this.powerBackup = powerBackup;
	}

	public String getPriceRange() {
		return priceRange;
	}

	public void setPriceRange(String priceRange) {
		this.priceRange = priceRange;
	}

	public String getAllIncluivePrice() {
		return allIncluivePrice;
	}

	public void setAllIncluivePrice(String allIncluivePrice) {
		this.allIncluivePrice = allIncluivePrice;
	}

	public String getPriceNegotable() {
		return priceNegotable;
	}

	public void setPriceNegotable(String priceNegotable) {
		this.priceNegotable = priceNegotable;
	}

	public String getTaxAndGovChargesExcluded() {
		return taxAndGovChargesExcluded;
	}

	public void setTaxAndGovChargesExcluded(String taxAndGovChargesExcluded) {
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

	public String getLoanFacilityAvailable() {
		return loanFacilityAvailable;
	}

	public void setLoanFacilityAvailable(String loanFacilityAvailable) {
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

	public java.util.List<String> getPhotos() {
		return photos;
	}

	public void setPhotos(java.util.List<String> photos) {
		this.photos = photos;
	}

	public IsActive getIsActive() {
		return isActive;
	}

	public void setIsActive(IsActive isActive) {
		this.isActive = isActive;
	}



	public java.util.Date getCreateAt() {
		return createAt;
	}

	public void setCreateAt(java.util.Date createAt) {
		this.createAt = createAt;
	}

	public java.util.Date getUpdateAt() {
		return updateAt;
	}

	public void setUpdateAt(java.util.Date updateAt) {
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

	public String getAreaAdminAmId() {
		return areaAdminAmId;
	}

	public void setAreaAdminAmId(String areaAdminAmId) {
		this.areaAdminAmId = areaAdminAmId;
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
    
	public String getPurpose() { return purpose; }
	public void setPurpose(String purpose) { this.purpose = purpose; }
	public String getKind() { return kind; }
	public void setKind(String kind) { this.kind = kind; }
	public String getProject() { return project; }
	public void setProject(String project) { this.project = project; }
	public String getHouseNo() { return houseNo; }
	public void setHouseNo(String houseNo) { this.houseNo = houseNo; }
	public String getSubLocality() { return subLocality; }
	public void setSubLocality(String subLocality) { this.subLocality = subLocality; }
	public String getPricePerSqFt() { return pricePerSqFt; }
	public void setPricePerSqFt(String pricePerSqFt) { this.pricePerSqFt = pricePerSqFt; }
	public String getMaintenanceMonthly() { return maintenanceMonthly; }
	public void setMaintenanceMonthly(String maintenanceMonthly) { this.maintenanceMonthly = maintenanceMonthly; }
	public String getExpectedRentalIncome() { return expectedRentalIncome; }
	public void setExpectedRentalIncome(String expectedRentalIncome) { this.expectedRentalIncome = expectedRentalIncome; }
	public String getBookingAmount() { return bookingAmount; }
	public void setBookingAmount(String bookingAmount) { this.bookingAmount = bookingAmount; }
	public String getAnnualDues() { return annualDues; }
	public void setAnnualDues(String annualDues) { this.annualDues = annualDues; }
	public String getMembershipCharge() { return membershipCharge; }
	public void setMembershipCharge(String membershipCharge) { this.membershipCharge = membershipCharge; }
	public String getExpectedRent() { return expectedRent; }
	public void setExpectedRent(String expectedRent) { this.expectedRent = expectedRent; }
	public String getElectricityWaterExcluded() { return electricityWaterExcluded; }
	public void setElectricityWaterExcluded(String electricityWaterExcluded) { this.electricityWaterExcluded = electricityWaterExcluded; }
	public String getRentPricePerSqFt() { return rentPricePerSqFt; }
	public void setRentPricePerSqFt(String rentPricePerSqFt) { this.rentPricePerSqFt = rentPricePerSqFt; }
	public String getMaintenanceAmount() { return maintenanceAmount; }
	public void setMaintenanceAmount(String maintenanceAmount) { this.maintenanceAmount = maintenanceAmount; }
	public String getMaintenancePeriod() { return maintenancePeriod; }
	public void setMaintenancePeriod(String maintenancePeriod) { this.maintenancePeriod = maintenancePeriod; }
	public String getBookingAmountRent() { return bookingAmountRent; }
	public void setBookingAmountRent(String bookingAmountRent) { this.bookingAmountRent = bookingAmountRent; }
	public String getSecurityDeposit() { return securityDeposit; }
	public void setSecurityDeposit(String securityDeposit) { this.securityDeposit = securityDeposit; }
	public String getSecurityDepositType() { return securityDepositType; }
	public void setSecurityDepositType(String securityDepositType) { this.securityDepositType = securityDepositType; }
	public String getAvailabilityStatus() { return availabilityStatus; }
	public void setAvailabilityStatus(String availabilityStatus) { this.availabilityStatus = availabilityStatus; }
	public String getPossessionBy() { return possessionBy; }
	public void setPossessionBy(String possessionBy) { this.possessionBy = possessionBy; }
	public String getAvailableFrom() { return availableFrom; }
	public void setAvailableFrom(String availableFrom) { this.availableFrom = availableFrom; }
	public String getWillingToRentTo() { return willingToRentTo; }
	public void setWillingToRentTo(String willingToRentTo) { this.willingToRentTo = willingToRentTo; }
	public String getBuilderFloorType() { return builderFloorType; }
	public void setBuilderFloorType(String builderFloorType) { this.builderFloorType = builderFloorType; }
	public String getBhkType() { return bhkType; }
	public void setBhkType(String bhkType) { this.bhkType = bhkType; }
	public String getPlotArea() { return plotArea; }
	public void setPlotArea(String plotArea) { this.plotArea = plotArea; }
	public String getOtherRooms() { return otherRooms; }
	public void setOtherRooms(String otherRooms) { this.otherRooms = otherRooms; }
	public String getHighlights() { return highlights; }
	public void setHighlights(String highlights) { this.highlights = highlights; }
	public String getOpenSides() { return openSides; }
	public void setOpenSides(String openSides) { this.openSides = openSides; }
	public String getAgeOfPropertyYears() { return ageOfPropertyYears; }
	public void setAgeOfPropertyYears(String ageOfPropertyYears) { this.ageOfPropertyYears = ageOfPropertyYears; }
	public String getWashroomFacility() { return washroomFacility; }
	public void setWashroomFacility(String washroomFacility) { this.washroomFacility = washroomFacility; }
	public String getFurnishingFacility() { return furnishingFacility; }
	public void setFurnishingFacility(String furnishingFacility) { this.furnishingFacility = furnishingFacility; }
	public String getLiftFacility() { return liftFacility; }
	public void setLiftFacility(String liftFacility) { this.liftFacility = liftFacility; }
	public String getParkingFacility() { return parkingFacility; }
	public void setParkingFacility(String parkingFacility) { this.parkingFacility = parkingFacility; }
	public String getWashroomType() { return washroomType; }
	public void setWashroomType(String washroomType) { this.washroomType = washroomType; }
	public String getShopParkingType() { return shopParkingType; }
	public void setShopParkingType(String shopParkingType) { this.shopParkingType = shopParkingType; }
	public String getWarehouseWashrooms() { return warehouseWashrooms; }
	public void setWarehouseWashrooms(String warehouseWashrooms) { this.warehouseWashrooms = warehouseWashrooms; }
	public String getOwnershipCoopSociety() { return ownershipCoopSociety; }
	public void setOwnershipCoopSociety(String ownershipCoopSociety) { this.ownershipCoopSociety = ownershipCoopSociety; }
	public String getApprovedBy() { return approvedBy; }
	public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }
	public String getIsPreLeased() { return isPreLeased; }
	public void setIsPreLeased(String isPreLeased) { this.isPreLeased = isPreLeased; }

    public String getPropertyName() { return propertyName; }
    public void setPropertyName(String propertyName) { this.propertyName = propertyName; }
    public String getAboutProperty() { return aboutProperty; }
    public void setAboutProperty(String aboutProperty) { this.aboutProperty = aboutProperty; }
    public String getPropertyAddress() { return propertyAddress; }
    public void setPropertyAddress(String propertyAddress) { this.propertyAddress = propertyAddress; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getTaluka() { return taluka; }
    public void setTaluka(String taluka) { this.taluka = taluka; }
    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }
    public String getLatitude() { return latitude; }
    public void setLatitude(String latitude) { this.latitude = latitude; }
    public String getLongitude() { return longitude; }
    public void setLongitude(String longitude) { this.longitude = longitude; }
    public String getTotalPlotArea() { return totalPlotArea; }
    public void setTotalPlotArea(String totalPlotArea) { this.totalPlotArea = totalPlotArea; }
    public String getReraNumber() { return reraNumber; }
    public void setReraNumber(String reraNumber) { this.reraNumber = reraNumber; }
    public List<String> getAmenitiesList() { return amenitiesList; }
    public void setAmenitiesList(List<String> amenitiesList) { this.amenitiesList = amenitiesList; }
    public Double getPropertyPrice() { return propertyPrice; }
    public void setPropertyPrice(Double propertyPrice) { this.propertyPrice = propertyPrice; }
    public Double getPropertyDiscount() { return propertyDiscount; }
    public void setPropertyDiscount(Double propertyDiscount) { this.propertyDiscount = propertyDiscount; }
    public String getCommissionType() { return commissionType; }
    public void setCommissionType(String commissionType) { this.commissionType = commissionType; }
    public Double getCommissionValue() { return commissionValue; }
    public void setCommissionValue(Double commissionValue) { this.commissionValue = commissionValue; }
    public String getAgentBenefits() { return agentBenefits; }
    public void setAgentBenefits(String agentBenefits) { this.agentBenefits = agentBenefits; }
    public String getReraStatus() { return reraStatus; }
    public void setReraStatus(String reraStatus) { this.reraStatus = reraStatus; }
    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    public String getPossessionStatus() { return possessionStatus; }
    public void setPossessionStatus(String possessionStatus) { this.possessionStatus = possessionStatus; }
    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
    public String getFurnishing() { return furnishing; }
    public void setFurnishing(String furnishing) { this.furnishing = furnishing; }
    public String getBoundaryWall() { return boundaryWall; }
    public void setBoundaryWall(String boundaryWall) { this.boundaryWall = boundaryWall; }
    public String getGatedCommunity() { return gatedCommunity; }
    public void setGatedCommunity(String gatedCommunity) { this.gatedCommunity = gatedCommunity; }
    public String getConstructionAge() { return constructionAge; }
    public void setConstructionAge(String constructionAge) { this.constructionAge = constructionAge; }
    public String getFacing() { return facing; }
    public void setFacing(String facing) { this.facing = facing; }
    public String getOverlooking() { return overlooking; }
    public void setOverlooking(String overlooking) { this.overlooking = overlooking; }
    public String getPriceNegotiable() { return priceNegotiable; }
    public void setPriceNegotiable(String priceNegotiable) { this.priceNegotiable = priceNegotiable; }
    public String getKhataNumber() { return khataNumber; }
    public void setKhataNumber(String khataNumber) { this.khataNumber = khataNumber; }
    public Boolean getIsOwnProject() { return isOwnProject; }
    public void setIsOwnProject(Boolean isOwnProject) { this.isOwnProject = isOwnProject; }
    public Integer getNumberOfPlots() { return numberOfPlots; }
    public void setNumberOfPlots(Integer numberOfPlots) { this.numberOfPlots = numberOfPlots; }

    public String getLayoutUrl() { return layoutUrl; }
    public void setLayoutUrl(String layoutUrl) { this.layoutUrl = layoutUrl; }
    public String getReraCertificateUrl() { return reraCertificateUrl; }
    public void setReraCertificateUrl(String reraCertificateUrl) { this.reraCertificateUrl = reraCertificateUrl; }
    public String getBrochureUrl() { return brochureUrl; }
    public void setBrochureUrl(String brochureUrl) { this.brochureUrl = brochureUrl; }
}
