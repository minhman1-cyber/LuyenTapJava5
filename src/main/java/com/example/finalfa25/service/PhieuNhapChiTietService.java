package com.example.finalfa25.service;

import com.example.finalfa25.model.PhieuNhapChiTiet;
import com.example.finalfa25.repository.PhieuNhapChiTietRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhieuNhapChiTietService {
    @Autowired
    PhieuNhapChiTietRepo phieuNhapChiTietRepo;

    public List<PhieuNhapChiTiet> getAll(){
        return phieuNhapChiTietRepo.findAll();
    }

    public List<PhieuNhapChiTiet> getALlByKG(Float min, Float max){
        return phieuNhapChiTietRepo.getPhieuNhapChiTietByGiaNhapBetween(min, max);
    }

    public List<PhieuNhapChiTiet> gettALlByCBB(Integer id){
        return phieuNhapChiTietRepo.getPhieuNhapChiTietByPhieuNhap_Id(id);
    }


    public PhieuNhapChiTiet getOne(Integer id){
        return phieuNhapChiTietRepo.findById(id).get();
    }

    public void them(PhieuNhapChiTiet phieuNhapChiTiet){
        phieuNhapChiTietRepo.save(phieuNhapChiTiet);
    }
}
