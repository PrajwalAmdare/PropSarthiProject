package com.tushar.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.tushar.Model.BannerImages;
import com.tushar.repository.BannerRepo;

@Service
public class BannerService extends BaseServices {

	public void save(BannerImages banner) {
		// TODO Auto-generated method stub
		bannerRepo.save(banner);
	}

	public List<BannerImages> findAll() {
		// TODO Auto-generated method stub
		return bannerRepo.findAll();
	}

	public boolean existsById(Long id) {
		// TODO Auto-generated method stub
		return bannerRepo.existsById(id);
	}

	public Optional<BannerImages> findById(Long id) {
		// TODO Auto-generated method stub
		return bannerRepo.findById(id);
	}

	public void deleteById(Long id) {
		// TODO Auto-generated method stub
		bannerRepo.deleteById(id);
	}

}
