package com.example.finalfa25.controller;

import com.example.finalfa25.model.PhieuNhap;
import com.example.finalfa25.model.PhieuNhapChiTiet;
import com.example.finalfa25.service.PhieuNhapChiTietService;
import com.example.finalfa25.service.PhieuNhapService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/phieu-nhap-chi-tiet")
public class PhieuNhapChiTietController {
    @Autowired
    PhieuNhapChiTietService phieuNhapChiTietService;

    @Autowired
    PhieuNhapService phieuNhapService;

    @ModelAttribute("listPhieuNhap")
    List<PhieuNhap> getPN(){
        return phieuNhapService.getAll();
    }

    @ModelAttribute("pnctt")
    PhieuNhapChiTiet getPncc(){
        return new PhieuNhapChiTiet();
    }

    @GetMapping("/hien-thi")
    private String hienThi(Model model){
        model.addAttribute("listChiTiet", phieuNhapChiTietService.getAll());
        return "/kiemtra/hienThi";
    }

    @PostMapping("/add")
    private String them(Model model, @ModelAttribute("pnctt") @Valid PhieuNhapChiTiet phieuNhapChiTiet, Errors errors){
        if(errors.hasErrors()){
            model.addAttribute("listChiTiet", phieuNhapChiTietService.getAll());
            return "/kiemtra/hienThi";
        }
        if(phieuNhapChiTiet.getGiaNhap() < 100){
            model.addAttribute("listChiTiet", phieuNhapChiTietService.getAll());
            return "/kiemtra/hienThi";
        }
        phieuNhapChiTietService.them(phieuNhapChiTiet);
        return "redirect:/phieu-nhap-chi-tiet/hien-thi";
    }

    @GetMapping("/detail/{id}")
    private String detail(@PathVariable("id") Integer id, Model model){
        model.addAttribute("pnct", phieuNhapChiTietService.getOne(id));
        return "/kiemtra/viewDetail";
    }

    @GetMapping("/tim-kiemkg")
    private String timKiemKg(@RequestParam("minA") Float min, @RequestParam("maxA") Float max, Model model){
        model.addAttribute("listChiTiet", phieuNhapChiTietService.getALlByKG(min, max));
        return "/kiemtra/hienThi";
    }

    @GetMapping("/tim-kiemcbb")
    private String timKiemcbb(@RequestParam("phieuNhap") Integer id, Model model){
        model.addAttribute("listChiTiet", phieuNhapChiTietService.gettALlByCBB(id));
        return "/kiemtra/hienThi";
    }
}
