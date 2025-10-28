package com.example.luyentapfa253.service;

import com.example.luyentapfa253.model.DonHang;
import com.example.luyentapfa253.repository.DonHangRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonHangService {
    @Autowired
    DonHangRepo donHangRepo;

    public List<DonHang> getAll(){
        return donHangRepo.findAll();
    }

    public Page<DonHang> getAllDueToPage(Pageable pageable){
        return donHangRepo.findAll(pageable);
    }

    public List<DonHang> getDonHangByTen(String ten){
        return donHangRepo.getDonHangByTenKhachHangContaining(ten);
    }

    public DonHang getDonHang(Integer id){
        return donHangRepo.findById(id).get();
    }

    public void add(DonHang donHang){
        donHangRepo.save(donHang);
    }

    public void edit(DonHang donHang){
        donHangRepo.save(donHang);
    }

    public void del(Integer id){
        donHangRepo.deleteById(id);
    }
}

