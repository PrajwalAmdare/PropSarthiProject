package com.tushar.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.tushar.DTOs.ApiResponse;
import com.tushar.DTOs.PropertySiteDTO;
import com.tushar.DTOs.PropertySiteRequest;
import com.tushar.Model.AreaAdmin;
import com.tushar.Model.PropertySite;
import com.tushar.Model.State;
import com.tushar.Model.StateDistrict;
import com.tushar.enumClasses.IsActive;
import com.tushar.util.UrlUtils;

@RestController
@RequestMapping("/api/propertieSite")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class PropertySiteController extends BaseControler {

	@GetMapping("/states")
	public ResponseEntity<ApiResponse<List<State>>> getAllStates() {
		List<String> activeStateNames = propertySiteRepository.findDistinctActiveStateNames();
		List<State> states = stateRepository.findByStateNameIn(activeStateNames);
		return ResponseEntity.ok(new ApiResponse<>(true, "States fetched successfully", states));
	}

	@GetMapping("/districts/{stateId}")
	public ResponseEntity<ApiResponse<List<StateDistrict>>> getDistrictsByStateId(@PathVariable int stateId) {
		Optional<State> stateOpt = stateRepository.findByStateId(stateId);
		if (!stateOpt.isPresent()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, "State not found for stateId: " + stateId, null));
		}

		String stateName = stateOpt.get().getStateName();
		List<String> activeDistrictNames = propertySiteRepository.findDistinctActiveDistrictNames(stateName);
		List<StateDistrict> districts = stateDistrictRepository.findByStateIdAndDistrictNameIn(stateId,
				activeDistrictNames);

		if (districts.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(false,
					"No districts found for stateId: " + stateId + " with properties", null));
		}

		return ResponseEntity.ok(new ApiResponse<>(true, "Districts fetched successfully", districts));
	}

	@PostMapping(path = "/createPropertieSite/{amId}", consumes = "multipart/form-data")
	public ResponseEntity<ApiResponse> createPropertyWithFiles(@PathVariable String amId,
			@ModelAttribute PropertySiteRequest dto,
			@RequestPart(value = "brochurePdf", required = false) MultipartFile brochurePdf,
			@RequestPart(value = "reraQrCode", required = false) MultipartFile reraQrCode,
			@RequestPart(value = "photos", required = false) List<MultipartFile> photos) {

		try {
			AreaAdmin owner = areaAdminRepo.findByAmId(amId)
					.orElseThrow(() -> new IllegalArgumentException("AreaAdmin not found: " + amId));

			PropertySite entity = mapDtoToEntity(dto);
			entity.setAreaAdmin(owner);
			entity.setIsActive(IsActive.Y);
			entity.setCreatedBy(amId);
			propertySiteRepository.save(entity); // first save (to get id)
			long id = entity.getId();

			/* ------- files -------- */
			if (brochurePdf != null && !brochurePdf.isEmpty()) {
				entity.setBrochurePdf(fileStorageService.storeFile(brochurePdf, "brochure_" + id));
			}
			if (reraQrCode != null && !reraQrCode.isEmpty()) {
				entity.setReraQrCode(fileStorageService.storeFile(reraQrCode, "qr_" + id));
			}
			if (photos != null && !photos.isEmpty()) {
				List<String> paths = IntStream.range(0, photos.size()).filter(i -> !photos.get(i).isEmpty())
						.mapToObj(i -> fileStorageService.storeFile(photos.get(i), "photo_" + id + "_" + (i + 1)))
						.collect(Collectors.toList());
				entity.setPhotos(paths);
			}

			propertySiteRepository.save(entity); // second save (files)
			propertySiteRepository.updateCreateDate(id);

			// ---------- FCM: property uploaded notification to Area Admin ----------
			try {
				String areaAdminToken = owner.getFcmToken(); // adjust getter name
				if (areaAdminToken != null && !areaAdminToken.isEmpty()) {
					String title = entity.getTitle() != null
							? entity.getTitle()
							: "New Property";

					notificationService.notifyPropertyUploaded(
							areaAdminToken,
							entity.getId(),
							title);
				}
			} catch (Exception pushEx) {
				// log only; do not break main flow
				pushEx.printStackTrace();
			}

			Map<String, Object> payload = new HashMap<>();
			payload.put("id", id);
			payload.put("amId", amId);

			return ResponseEntity.ok(new ApiResponse(true, "Property site created", payload));

		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse(false, "Error: " + ex.getMessage(), null));
		}
	}

	/* ------------ READ by AreaAdmin ------------ */
	@GetMapping("/getPropertiesByAreaAdmin/{areaAdminId}")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getPropertiesByAreaAdmin(@PathVariable String areaAdminId,
			HttpServletRequest req) {
		try {
			String basePath = UrlUtils.getBaseImagePath(req);

			List<PropertySite> entities = propertySiteRepository.findByAreaAdmin_AmIdOrderByIdDesc(areaAdminId);

			if (entities.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new ApiResponse<>(false, "No properties for this AreaAdmin", null));
			}

			List<PropertySiteDTO> dtoList = entities.stream().map(PropertySiteDTO::fromEntity)
					.collect(Collectors.toList());

			Map<String, Object> responseData = new HashMap<>();
			responseData.put("basePath", basePath);
			responseData.put("property", dtoList);

			return ResponseEntity.ok(new ApiResponse<>(true, "Success", responseData));
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, ex.getMessage(), null));
		}
	}

	@GetMapping("/GetpropertyByStatusStateAndDistrictForDashboard")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getExtendedFilteredProperties(
			@RequestParam(required = false) String stateName, @RequestParam(required = false) String districtName,
			@RequestParam(required = false) IsActive isActiveStatus, HttpServletRequest req) {

		try {
			String basePath = UrlUtils.getBaseImagePath(req);

			List<PropertySite> filteredProperties = propertySiteRepository
					.findByIsActiveAndStateNameIgnoreCaseAndDistrictNameIgnoreCaseOrderByIdDesc(isActiveStatus,
							stateName, districtName);

			List<PropertySiteDTO> dtoList = filteredProperties.stream().map(PropertySiteDTO::fromEntity)
					.collect(Collectors.toList());

			// Filter for READY_TO_MOVE and UNDER_CONSTRUCTION
			List<PropertySiteDTO> readyToMove = dtoList.stream()
					.filter(p -> p.getConstructionStatus() != null &&
							(p.getConstructionStatus().equalsIgnoreCase("READY_TO_MOVE") ||
									p.getConstructionStatus().equalsIgnoreCase("READY TO MOVE")))
					.collect(Collectors.toList());

			List<PropertySiteDTO> underConstruction = dtoList.stream()
					.filter(p -> p.getConstructionStatus() != null &&
							(p.getConstructionStatus().equalsIgnoreCase("UNDER_CONSTRUCTION") ||
									p.getConstructionStatus().equalsIgnoreCase("UNDER CONSTRUCTION")))
					.collect(Collectors.toList());

			// Get distinct area names
			Set<String> distinctAreas = dtoList.stream().map(PropertySiteDTO::getArea).filter(Objects::nonNull)
					.collect(Collectors.toCollection(TreeSet::new));

			// Get 4 random properties
			List<PropertySiteDTO> randomProperties = new ArrayList<>(dtoList);
			Collections.shuffle(randomProperties);
			randomProperties = randomProperties.stream().limit(4).collect(Collectors.toList());

			// Prepare response data
			Map<String, Object> data = new HashMap<>();
			data.put("basePath", basePath);
			data.put("allProperties", dtoList);
			data.put("readyToMove", readyToMove);
			data.put("underConstruction", underConstruction);
			data.put("distinctAreas", distinctAreas);
			data.put("randomProperties", randomProperties);

			return ResponseEntity.ok(new ApiResponse<>(true, "Filtered and Segmented Property List", data));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "Invalid status value: " + isActiveStatus, null));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
		}
	}

	@GetMapping("/searchPropertyByStatusStateDistrictAndSearchkeywordForDashboard")
	public ResponseEntity<ApiResponse<Map<String, Object>>> searchProperties(
			@RequestParam(required = false) String stateName, @RequestParam(required = false) String districtName,
			@RequestParam(required = false) IsActive isActiveStatus,
			@RequestParam(required = false) String searchKeyword, HttpServletRequest req) {
		try {
			String basePath = UrlUtils.getBaseImagePath(req);

			List<PropertySiteDTO> filteredDTOs = propertySiteService.searchFilteredProperties(searchKeyword, stateName,
					districtName, isActiveStatus);

			Map<String, Object> data = new HashMap<>();
			data.put("basePath", basePath);
			data.put("property", filteredDTOs);

			return ResponseEntity
					.ok(new ApiResponse<>(true, "Search Property By Keyword and Segmented Property List", data));

		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "Invalid status value: " + searchKeyword, null));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
		}
	}

	@GetMapping("/filterPropertyByDashboard")
	public ResponseEntity<ApiResponse<Map<String, Object>>> filterPropertyDashboard(
			@RequestParam(required = false) String stateName,
			@RequestParam(required = false) String districtName,
			@RequestParam(required = false) IsActive isActiveStatus,
			@RequestParam(required = false) String area,
			@RequestParam(required = false) String propertyType,
			@RequestParam(required = false) Double priceMin,
			@RequestParam(required = false) Double priceMax,
			HttpServletRequest req) {

		try {
			String basePath = UrlUtils.getBaseImagePath(req);

			List<PropertySiteDTO> filtered = propertySiteService.filterProperties(
					stateName, districtName, isActiveStatus, area, propertyType, priceMin, priceMax);

			Map<String, Object> data = new HashMap<>();
			data.put("basePath", basePath);
			data.put("property", filtered);

			return ResponseEntity.ok(new ApiResponse<>(true, "Filtered property list", data));

		} catch (Exception e) {
			e.printStackTrace(); // for server logs
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
		}
	}

	/* ------------ READ all ------------ */
	@GetMapping("/AllProperties")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getAllProperties(HttpServletRequest req) {
		try {
			String basePath = UrlUtils.getBaseImagePath(req);

			List<PropertySite> properties = propertySiteRepository.findAll();

			List<PropertySiteDTO> dtoList = properties.stream().map(property -> PropertySiteDTO.fromEntity(property))
					.collect(Collectors.toList());

			Map<String, Object> data = new HashMap<>();
			data.put("basePath", basePath);
			data.put("property", dtoList);

			return ResponseEntity.ok(new ApiResponse<>(true, "Success", data));
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + ex.getMessage(), null));
		}
	}

	/* ------------ READ all by isActive ------------ */
	@GetMapping("/AllSiteList/isActive/{flag}")
	public ResponseEntity<ApiResponse<Map<String, Object>>> allSiteListByIsActive(@PathVariable String flag,
			HttpServletRequest req) {
		try {
			String basePath = UrlUtils.getBaseImagePath(req);

			IsActive status = IsActive.valueOf(flag);

			List<PropertySite> properties = propertySiteRepository.findAllByIsActiveOrderByIdDesc(status);

			List<PropertySiteDTO> dtoList = properties.stream().map(property -> PropertySiteDTO.fromEntity(property))
					.collect(Collectors.toList());

			Map<String, Object> data = new HashMap<>();
			data.put("basePath", basePath);
			data.put("property", dtoList);

			return ResponseEntity.ok(new ApiResponse<>(true, "Success", data));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Invalid status value: " + flag, null));
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + ex.getMessage(), null));
		}
	}

	/* ------------ READ by ID ------------ */
	@GetMapping("/GetById/{id}")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getById(@PathVariable long id, HttpServletRequest req) {
		String basePath = UrlUtils.getBaseImagePath(req);

		return propertySiteRepository.findById(id).map(property -> {
			PropertySiteDTO dto = PropertySiteDTO.fromEntity(property);

			Map<String, Object> data = new HashMap<>();
			data.put("Property", dto);
			data.put("basePath", basePath);

			return ResponseEntity.ok(new ApiResponse<>(true, "Success", data));
		}).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(new ApiResponse<>(false, "Property not found", null)));
	}

	/* ------------ UPDATE isActive ------------ */
	@PutMapping("/UpdateisActive/{flag}")
	public ResponseEntity<ApiResponse> updateIsActive(@PathVariable String flag, @RequestParam long id,
			@RequestParam("Cid") String cid) {

		return propertySiteRepository.findById(id).<ResponseEntity<ApiResponse>>map(p -> {
			p.setIsActive(IsActive.valueOf(flag));
			p.setUpdateAt(new Date());
			p.setUpdatedBy(cid);
			propertySiteRepository.save(p);
			return ResponseEntity.ok(new ApiResponse(true, "Updated", null));
		}).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(new ApiResponse(false, "Property not found", null)));
	}

	/* ---------- helper ---------- */
	private PropertySite mapDtoToEntity(PropertySiteRequest req) {
		PropertySite p = new PropertySite();
		BeanUtils.copyProperties(req, p);
		return p;
	}

	@GetMapping("/getAllStatesFromPropertySite")
	public ResponseEntity<ApiResponse<List<String>>> getStates() {
		try {
			List<String> states = propertySiteRepository.findDistinctStates();
			return ResponseEntity.ok(new ApiResponse<>(true, "States fetched", states));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
		}
	}

	@GetMapping("/getDistrictsByStateFromPropertySite/{stateName}")
	public ResponseEntity<ApiResponse<List<String>>> getDistrictsByState(@PathVariable String stateName) {
		try {
			List<String> districts = propertySiteRepository.findDistrictsByState(stateName);
			return ResponseEntity.ok(new ApiResponse<>(true, "Districts fetched", districts));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
		}
	}

	@GetMapping("/countPropertiesByAreaAdmin/{amId}")
	public ResponseEntity<ApiResponse<Long>> countPropertiesByAreaAdmin(@PathVariable String amId) {
		try {
			Long count = propertySiteRepository.countByAreaAdmin_AmId(amId);
			return ResponseEntity.ok(new ApiResponse<>(true, "Total properties fetched", count));
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error occurred: " + ex.getMessage(), null));
		}
	}

	// Total property
	@GetMapping("/countAllProperties")
	public ResponseEntity<ApiResponse<Long>> countAllProperties() {
		try {
			Long count = propertySiteRepository.count();
			return ResponseEntity.ok(new ApiResponse<>(true, "Total properties in system", count));
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error occurred: " + ex.getMessage(), null));
		}
	}

	// sold property
	@GetMapping("/countAllSoldProperties/{status}")
	public ResponseEntity<ApiResponse<Long>> countAllSoldProperties(@PathVariable IsActive status) {
		try {
			Long count = propertySiteRepository.countByIsActive(status);
			String statusLabel = (status == IsActive.N ? "Sold/Inactive" : "Active");
			String message = statusLabel + " property count fetched successfully";

			return ResponseEntity.ok(new ApiResponse<>(true, message, count));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
		}
	}

	@PutMapping("/updatePropertyStatus/{Id}")
	public ResponseEntity<ApiResponse<Void>> updatePropertyStatus(@PathVariable long Id,
			@RequestParam String adminId, @RequestParam IsActive status) {

		PropertySite prop = propertySiteRepository.findById(Id)
				.orElseThrow(() -> new IllegalArgumentException("Property not found with id: " + Id));

		prop.setIsActive(status);
		prop.setUpdateAt(new Date());
		prop.setUpdatedBy(adminId);
		propertySiteRepository.save(prop);

		// ✅ Notify Area Admin
		try {
			if (prop.getAreaAdmin() != null && prop.getAreaAdmin().getFcmToken() != null) {
				if (status == IsActive.N) {
					notificationService.notifyPropertySold(prop.getAreaAdmin().getFcmToken(), Id, "Confirmed");
				} else if (status == IsActive.Y) {
					notificationService.notifyPropertyUploaded(prop.getAreaAdmin().getFcmToken(), Id, prop.getTitle());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		String message = status == IsActive.Y ? "property is verified" : "Property is blocked/Sold";
		return ResponseEntity.ok(new ApiResponse<>(true, message, null));
	}

	@PutMapping("/markPropertyAsSold/{amId}/{Id}")
	public ResponseEntity<ApiResponse<Void>> markPropertyAsSold(@PathVariable String amId,
			@PathVariable long Id) {
		return updatePropertyStatus(Id, amId, IsActive.N);
	}

	/* ------------ UPDATE full property site ------------ */
	@PutMapping(path = "/updatePropertieSite/{amId}/{id}", consumes = "multipart/form-data")
	public ResponseEntity<ApiResponse> updatePropertieSite(
			@PathVariable String amId,
			@PathVariable long id,
			@ModelAttribute PropertySiteRequest dto,
			@RequestPart(value = "brochurePdf", required = false) MultipartFile brochurePdf,
			@RequestPart(value = "reraQrCode", required = false) MultipartFile reraQrCode,
			@RequestPart(value = "photos", required = false) List<MultipartFile> photos) {

		try {
			PropertySite existing = propertySiteRepository.findById(id)
					.orElseThrow(() -> new IllegalArgumentException("Property not found with id: " + id));

			// Validate that the area admin exists
			areaAdminRepo.findByAmId(amId)
					.orElseThrow(() -> new IllegalArgumentException("AreaAdmin not found: " + amId));

			// Copy updated scalar fields onto existing entity
			BeanUtils.copyProperties(dto, existing,
					"id", "createdBy", "isActive", "createAt", "photos", "brochurePdf", "reraQrCode");

			existing.setUpdatedBy(amId);
			existing.setUpdateAt(new Date());

			// Replace files only if new ones are provided
			if (brochurePdf != null && !brochurePdf.isEmpty()) {
				existing.setBrochurePdf(fileStorageService.storeFile(brochurePdf, "brochure_" + id));
			}
			if (reraQrCode != null && !reraQrCode.isEmpty()) {
				existing.setReraQrCode(fileStorageService.storeFile(reraQrCode, "qr_" + id));
			}
			if (photos != null && !photos.isEmpty()) {
				List<String> paths = IntStream.range(0, photos.size())
						.filter(i -> !photos.get(i).isEmpty())
						.mapToObj(i -> fileStorageService.storeFile(photos.get(i), "photo_" + id + "_" + (i + 1)))
						.collect(Collectors.toList());
				existing.setPhotos(paths);
			}

			propertySiteRepository.save(existing);

			Map<String, Object> payload = new HashMap<>();
			payload.put("id", id);
			payload.put("amId", amId);
			return ResponseEntity.ok(new ApiResponse(true, "Property site updated successfully", payload));

		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse(false, e.getMessage(), null));
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse(false, "Error: " + ex.getMessage(), null));
		}
	}

	/* ------------ DELETE property site ------------ */
	@DeleteMapping("/deletePropertySite/{id}")
	public ResponseEntity<ApiResponse<String>> deletePropertySite(@PathVariable long id) {
		try {
			PropertySite property = propertySiteRepository.findById(id)
					.orElseThrow(() -> new IllegalArgumentException("Property not found with id: " + id));

			// ✅ Step 1: Delete any Leads linked to this property's Inquiries
			// (Lead.AddNotes cascade automatically; Lead has FK to Inquiry)
			List<com.tushar.Model.Inquiry> inquiries = inquiryRepository.findByProperty_Id(id);
			for (com.tushar.Model.Inquiry inquiry : inquiries) {
				List<com.tushar.Model.Lead> leads = leadsRepo.findByInquiry_Id(inquiry.getId());
				leadsRepo.deleteAll(leads); // notes cascade via CascadeType.ALL
			}

			// ✅ Step 2: Delete associated files from storage
			if (property.getBrochurePdf() != null) {
				fileStorageService.deleteFile(property.getBrochurePdf());
			}
			if (property.getReraQrCode() != null) {
				fileStorageService.deleteFile(property.getReraQrCode());
			}
			if (property.getPhotos() != null) {
				for (String photo : property.getPhotos()) {
					fileStorageService.deleteFile(photo);
				}
			}

			// ✅ Step 3: Delete property (inquiries cascade via CascadeType.ALL)
			propertySiteRepository.deleteById(id);
			return ResponseEntity.ok(new ApiResponse<>(true, "Property deleted successfully", null));

		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, e.getMessage(), null));
		} catch (Exception ex) {
			ex.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error deleting property: " + ex.getMessage(), null));
		}
	}
}