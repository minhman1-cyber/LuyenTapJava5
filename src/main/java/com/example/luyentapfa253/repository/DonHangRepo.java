package com.example.luyentapfa253.repository;

import com.example.luyentapfa253.model.DonHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DonHangRepo extends JpaRepository<DonHang, Integer> {
    public List<DonHang> getDonHangByTenKhachHangContaining(String searchContent);
}
