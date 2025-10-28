package com.example.luyentapfa253.service;

import com.example.luyentapfa253.model.SanPham;
import com.example.luyentapfa253.repository.SanPhamRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SanPhamService {
    @Autowired
    SanPhamRepo sanPhamRepo;

    public List<SanPham> getAll(){
        return sanPhamRepo.findAll();
    }
}
