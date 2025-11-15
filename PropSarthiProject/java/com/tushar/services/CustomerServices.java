package com.tushar.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.tushar.DTOs.InquiryDTO;
import com.tushar.Model.Customers;
import com.tushar.Model.Inquiry;
import com.tushar.Model.PropertySite;
import com.tushar.enumClasses.IsActive;

@Service
public class CustomerServices extends BaseServices{

	 public Customers addFavoriteProperty(String cId, Long propertyId) {
	        Customers customer = customerRepo.findBycId(cId)
	                .orElseThrow(() -> new RuntimeException("Customer not found with cId: " + cId));
	        PropertySite property = propertySiteRepository.findById(propertyId)
	                .orElseThrow(() -> new RuntimeException("Property not found with ID: " + propertyId));

	        if (!customer.getFavoriteProperties().contains(property)) {
	            customer.getFavoriteProperties().add(property);
	        }
	        return customerRepo.save(customer);
	    }

	    public Customers removeFavoriteProperty(String cId, Long propertyId) {
	        Customers customer = customerRepo.findBycId(cId)
	                .orElseThrow(() -> new RuntimeException("Customer not found with cId: " + cId));
	        PropertySite property = propertySiteRepository.findById(propertyId)
	                .orElseThrow(() -> new RuntimeException("Property not found with ID: " + propertyId));

	        customer.getFavoriteProperties().remove(property);
	        return customerRepo.save(customer);
	    }

	    public List<PropertySite> getFavoriteProperties(String cId) {
	        Customers customer = customerRepo.findBycId(cId)
	                .orElseThrow(() -> new RuntimeException("Customer not found with cId: " + cId));
	        return customer.getFavoriteProperties();
	    }

	    public Page<InquiryDTO> getActiveInquiriesByAreaAdmin(String areaAdminAmId,IsActive isActive, int page, int size) {
	        Pageable pageable = PageRequest.of(page, size, Sort.by("createAt").descending());

	        Page<Inquiry> inquiries = inquiryRepository.findByProperty_AreaAdmin_AmIdAndProperty_IsActive(
	                areaAdminAmId, isActive, pageable);

	        return inquiries.map(InquiryDTO::fromEntity);
	    }
}
