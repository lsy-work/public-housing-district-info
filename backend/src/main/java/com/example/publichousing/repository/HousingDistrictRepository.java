package com.example.publichousing.repository;

import com.example.publichousing.model.HousingDistrict;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HousingDistrictRepository extends JpaRepository<HousingDistrict, Long> {
}
