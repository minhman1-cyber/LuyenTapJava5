package com.example.finalfa25.repository;

import com.example.finalfa25.model.PhieuNhapChiTiet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhieuNhapChiTietRepo extends JpaRepository<PhieuNhapChiTiet, Integer> {
    public List<PhieuNhapChiTiet> getPhieuNhapChiTietByGiaNhapBetween(Float minA, Float maxA);

    public List<PhieuNhapChiTiet> getPhieuNhapChiTietByPhieuNhap_Id(Integer id);
}
