package com.tushar.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tushar.DTOs.PropertySiteDTO;
import com.tushar.Model.PropertySite;
import com.tushar.enumClasses.IsActive;
import com.tushar.repository.PropertySiteRepository;

@Service
public class PropertySiteService extends BaseServices {

	@Autowired
	PropertySiteRepository repository;

	public List<PropertySite> getAll() {
		return repository.findAll();
	}

	public Optional<PropertySite> getById(long id) {
		return repository.findById(id);
	}

	public PropertySite save(PropertySite property) {
		return repository.save(property);
	}

	public void delete(long id) {
		repository.deleteById(id);
	}

	public List<PropertySiteDTO> searchFilteredProperties(String searchKeyword, String stateName, String districtName,
			IsActive isActiveStatus) {

		List<PropertySite> filteredProperties = propertySiteRepository
				.findByIsActiveAndStateNameIgnoreCaseAndDistrictNameIgnoreCaseOrderByIdDesc(isActiveStatus, stateName,
						districtName);

		String keyword = (searchKeyword != null && !searchKeyword.trim().isEmpty()) ? searchKeyword.trim().toLowerCase()
				: null;

		List<PropertySite> searchedProperties = filteredProperties.stream().filter(property -> {
			if (keyword == null)
				return true;

			return containsIgnoreCase(property.getTitle(), keyword)
					|| containsIgnoreCase(property.getLocation(), keyword)
					|| containsIgnoreCase(property.getPrice(), keyword)
					|| containsIgnoreCase(property.getArea(), keyword)
					|| containsIgnoreCase(property.getPropertyType(), keyword)
					|| containsIgnoreCase(property.getBhkConfiguration(), keyword)
					|| containsIgnoreCase(property.getFurnishingStatus(), keyword)
					|| containsIgnoreCase(property.getConstructionStatus(), keyword)
					|| containsIgnoreCase(property.getAmenities(), keyword)
					|| containsIgnoreCase(property.getAgeOfProperty(), keyword)
					|| containsIgnoreCase(property.getWaterSource(), keyword)
					|| containsIgnoreCase(property.getPriceRange(), keyword)
					|| containsIgnoreCase(property.getCarpetArea(), keyword)
					|| containsIgnoreCase(property.getBuiltupArea(), keyword)
					|| containsIgnoreCase(property.getSuperBuiltupArea(), keyword)
					|| containsIgnoreCase(property.getNoOfBedrooms(), keyword)
					|| containsIgnoreCase(property.getNoOfBathroom(), keyword)
					|| containsIgnoreCase(property.getTitnoOfBalconies(), keyword)
					|| containsIgnoreCase(property.getCoveredParking(), keyword)
					|| containsIgnoreCase(property.getOpenParking(), keyword)
					|| containsIgnoreCase(property.getOwnershipType(), keyword)
					|| containsIgnoreCase(property.getNearbyLandmark(), keyword)
					|| containsIgnoreCase(property.getDescription(), keyword)
					|| containsIgnoreCase(property.getKeyHighlight(), keyword)
					|| containsIgnoreCase(property.getPropertySpecifiction(), keyword)
					|| containsIgnoreCase(property.getAmentitiesSection(), keyword)
					|| containsIgnoreCase(property.getAdditionalFeature(), keyword)
					|| containsIgnoreCase(property.getStateName(), keyword)
					|| containsIgnoreCase(property.getDistrictName(), keyword);
		}).collect(Collectors.toList());

		// Map entities to DTOs
		return searchedProperties.stream().map(PropertySiteDTO::fromEntity).collect(Collectors.toList());
	}

	private boolean containsIgnoreCase(String actual, String keyword) {
		if (actual == null || keyword == null)
			return false;
		return actual.toLowerCase().contains(keyword.toLowerCase());
	}

	public List<PropertySiteDTO> filterProperties(String stateName, String districtName, IsActive isActiveStatus,
			String area, String propertyType, Double priceMin, Double priceMax) {
		List<PropertySite> allProperties = propertySiteRepository.findAll();

		return allProperties.stream()
				.filter(p -> stateName == null
						|| (p.getStateName() != null && p.getStateName().equalsIgnoreCase(stateName)))
				.filter(p -> districtName == null
						|| (p.getDistrictName() != null && p.getDistrictName().equalsIgnoreCase(districtName)))
				.filter(p -> isActiveStatus == null || (p.getIsActive() != null && p.getIsActive() == isActiveStatus))
				.filter(p -> propertyType == null || containsIgnoreCase(p.getPropertyType(), propertyType))
				.filter(p -> area == null || containsIgnoreCase(p.getArea(), area)).filter(p -> {
					try {
						if (p.getPrice() == null)
							return false;
						double propertyPrice = Double.parseDouble(p.getPrice());
						return (priceMin == null || propertyPrice >= priceMin)
								&& (priceMax == null || propertyPrice <= priceMax);
					} catch (NumberFormatException e) {
						return false;
					}
				}).map(PropertySiteDTO::fromEntity).collect(Collectors.toList());
	}

}
