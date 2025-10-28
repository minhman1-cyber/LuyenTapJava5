package com.example.finalfa25.service;

import com.example.finalfa25.model.PhieuNhap;
import com.example.finalfa25.repository.PhieuNhapRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhieuNhapService {
    @Autowired
    PhieuNhapRepo phieuNhapRepo;

    public List<PhieuNhap> getAll(){
        return phieuNhapRepo.findAll();
    }
}
