package com.tushar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tushar.Model.OTPRecord;


@Repository
public interface OTPRepo extends JpaRepository<OTPRecord, Long> {
    OTPRecord findTopByMobileOrderByTimestampDesc(String mobile);

	OTPRecord findByMobileAndOtp(String mobile, String otp);
}