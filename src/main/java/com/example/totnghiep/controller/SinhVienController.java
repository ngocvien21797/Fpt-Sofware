package com.example.totnghiep.controller;

import com.example.totnghiep.service.SinhVienService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class SinhVienController {

    private final SinhVienService sinhVienService;

    public SinhVienController(SinhVienService sinhVienService) {
        this.sinhVienService = sinhVienService;
    }

    @GetMapping("/sinhvien")
    public String showForm(Model model) {
        model.addAttribute("dsTruong", sinhVienService.getAllTruong());
        model.addAttribute("dsNganh", sinhVienService.getAllNganh());
        return "sinhvien";   // templates/sinhvien.html
    }

    @PostMapping("/sinhvien")
    public String submitForm(
            @RequestParam("soCmnd") String soCmnd,
            @RequestParam("hoTen") String hoTen,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "soDt", required = false) String soDt,
            @RequestParam(value = "diaChi", required = false) String diaChi,
            @RequestParam("maTruong") String maTruong,
            @RequestParam("maNganh") String maNganh,
            @RequestParam(value = "heTN", required = false) String heTN,
            @RequestParam("ngayTN")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate ngayTN,
            @RequestParam(value = "loaiTN", required = false) String loaiTN
    ) {
        sinhVienService.saveThongTinTotNghiep(
                soCmnd, hoTen, email, soDt, diaChi,
                maTruong, maNganh, heTN, ngayTN, loaiTN
        );
        return "redirect:/sinhvien?success";
    }
}
