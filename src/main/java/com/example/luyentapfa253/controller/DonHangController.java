package com.example.luyentapfa253.controller;

import com.example.luyentapfa253.model.DonHang;
import com.example.luyentapfa253.model.SanPham;
import com.example.luyentapfa253.service.DonHangService;
import com.example.luyentapfa253.service.SanPhamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/donhang")
public class DonHangController {
    @Autowired
    DonHangService donHangService;

    @Autowired
    SanPhamService sanPhamService;

    @ModelAttribute("listSanPham")
    List<SanPham> getSP(){return sanPhamService.getAll();}

    @GetMapping("/hien-thi")
    private String hienThi(Model model, @ModelAttribute("dh") DonHang donHang){
        model.addAttribute("listDonHang", donHangService.getAll());
        return "/donhang/hienThi";
    }

    @GetMapping("/xoa")
    private String xoa(@RequestParam("id") Integer id){
        donHangService.del(id);
        return "redirect:/donhang/hien-thi";
    }

    @GetMapping("/phanTrang")
    private String phanTrang(@RequestParam(name = "page", defaultValue = "0", required = false) Integer page, Model model){
        int pageSize = 2;
        Pageable pageable = PageRequest.of(page, pageSize);
        model.addAttribute("listDonHang", donHangService.getAllDueToPage(pageable));
        return "/donhang/phanTrang";
    }

    @PostMapping("/them")
    private String them(Model model, @ModelAttribute("dh") @Valid DonHang donHang, Errors errors){
        if(errors.hasErrors()){
            model.addAttribute("listDonHang", donHangService.getAll());
            return "/donhang/hienThi";
        }
        donHangService.add(donHang);
        return "redirect:/donhang/hien-thi";
    }
    @GetMapping("/viewUpdate/{id}")
    private String viewUpdate(@PathVariable("id") Integer id, Model model){
        model.addAttribute("donHang", donHangService.getDonHang(id));
        return "/donhang/viewUpdate";
    }

    @PostMapping("/sua")
    private String sua(DonHang donHang){
        donHangService.add(donHang);
        return "redirect:/donhang/hien-thi";
    }

    @GetMapping("/timKiem")
    private String timKiem(@RequestParam("searchContent") String searchContent, Model model){
        model.addAttribute("listDonHang", donHangService.getDonHangByTen(searchContent));
        return "/donhang/hienThi";
    }

}
