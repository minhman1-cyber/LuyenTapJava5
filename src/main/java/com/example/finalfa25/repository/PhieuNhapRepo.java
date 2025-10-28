package com.example.finalfa25.repository;

import com.example.finalfa25.model.PhieuNhap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhieuNhapRepo extends JpaRepository<PhieuNhap, Integer> {
}
