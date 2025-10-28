package com.example.finalfa25.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "phieu_nhap_chi_tiet")
public class PhieuNhapChiTiet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ten_san_pham")
    private String tenSanPham;

    @Column(name = "so_luong")
    private Integer soLuong;

    @NotNull(message = "gia nhap khong duoc trong")
    @Positive(message = "gia nhap phai la so duong")
//    @Size(min = 100, message = "gia nhap phai lon hon 100")
    @Column(name = "gia_nhap")
    private Float giaNhap;

    @Column(name = "ngay_san_xuat")
    private Date ngaySanXuat;

    @ManyToOne
    @JoinColumn(name = "id_phieu_nhap", referencedColumnName = "id")
    private PhieuNhap phieuNhap;
}
