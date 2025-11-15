package com.tushar.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.tushar.DTOs.ApiResponse;
import com.tushar.DTOs.BannerImageDTO;
import com.tushar.Model.BannerImages;

@RestController
@RequestMapping("/api/Banner")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class BannerController extends BaseControler {

	@PostMapping("/saveBannerImage")
	public ResponseEntity<?> uploadFile(@RequestParam("photo") MultipartFile file) {
		try {
			if (file == null || file.isEmpty()) {
				return ResponseEntity.badRequest().body(new ApiResponse<>(false, "No file uploaded", null));
			}
			String fileName = fileStorageService.generateUniqueFilename(file.getOriginalFilename(), "Banner");
			String storedFileName = fileStorageService.storeFile(file, fileName);
			BannerImages banner = new BannerImages();
			banner.setBannerImages(storedFileName);
			bannerService.save(banner);

			return ResponseEntity.ok(new ApiResponse<>(true, "Banner image uploaded successfully", storedFileName));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "File upload failed: " + e.getMessage(), null));
		}
	}

	@GetMapping("/getAllBannerImages")
	public ResponseEntity<ApiResponse<List<BannerImageDTO>>> getAllBannerImages(HttpServletRequest req) {
		try {
			String basePath = req.getRequestURL().toString().split("/api/Banner/getAllBannerImages")[0] + "/images";

			List<BannerImages> bannerImagesList = bannerService.findAll();
			List<BannerImageDTO> dtoList = bannerImagesList.stream()
					.map(banner -> BannerImageDTO.fromEntity(banner, basePath)).collect(Collectors.toList());

			return ResponseEntity.ok(new ApiResponse<>(true, "Success", dtoList));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
		}
	}
	
	
	@DeleteMapping("/deleteBannerImage/{id}")
	public ResponseEntity<?> deleteBannerImage(@PathVariable Long id) {
	    try {
	        Optional<BannerImages> optionalBanner = bannerService.findById(id);
	        if (!optionalBanner.isPresent()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(new ApiResponse<>(false, "Banner image not found with ID: " + id, null));
	        }
	        BannerImages banner = optionalBanner.get();
	        String imageList = banner.getBannerImages();
	        if (imageList != null && !imageList.trim().isEmpty()) {
	            for (String imageName : imageList.split(",")) {
	                fileStorageService.deleteFile(imageName.trim());
	            }
	        }
	        bannerService.deleteById(id);
	        return ResponseEntity.ok(new ApiResponse<>(true, "Banner image deleted successfully", null));
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(new ApiResponse<>(false, "Failed to delete banner image: " + e.getMessage(), null));
	    }
	}

}
