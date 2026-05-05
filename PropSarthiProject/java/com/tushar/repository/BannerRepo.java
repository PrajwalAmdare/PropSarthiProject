package com.tushar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tushar.Model.BannerImages;

@Repository
public interface BannerRepo extends JpaRepository<BannerImages, Long>{

}
