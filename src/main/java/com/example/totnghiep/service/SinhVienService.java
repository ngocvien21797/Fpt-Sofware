package com.example.totnghiep.service;

import com.example.totnghiep.model.*;
import com.example.totnghiep.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class SinhVienService {

    private final TruongRepository truongRepository;
    private final NganhRepository nganhRepository;
    private final SinhVienRepository sinhVienRepository;
    private final TotNghiepRepository totNghiepRepository;

    public SinhVienService(TruongRepository truongRepository,
                           NganhRepository nganhRepository,
                           SinhVienRepository sinhVienRepository,
                           TotNghiepRepository totNghiepRepository) {
        this.truongRepository = truongRepository;
        this.nganhRepository = nganhRepository;
        this.sinhVienRepository = sinhVienRepository;
        this.totNghiepRepository = totNghiepRepository;
    }

    public List<Truong> getAllTruong() {
        return truongRepository.findAll();
    }

    public List<Nganh> getAllNganh() {
        return nganhRepository.findAll();
    }

    @Transactional
    public void saveThongTinTotNghiep(
            String soCmnd,
            String hoTen,
            String email,
            String soDt,
            String diaChi,
            String maTruong,
            String maNganh,
            String heTN,
            LocalDate ngayTN,
            String loaiTN
    ) {
        // Lưu SINHVIEN
        SinhVien sv = new SinhVien();
        sv.setSoCmnd(soCmnd);
        sv.setHoTen(hoTen);
        sv.setEmail(email);
        sv.setSoDt(soDt);
        sv.setDiaChi(diaChi);
        sinhVienRepository.save(sv);

        // Lưu TOT_NGHIEP
        TotNghiepId id = new TotNghiepId(soCmnd, maTruong, maNganh);
        TotNghiep tn = new TotNghiep();
        tn.setId(id);
        tn.setHeTN(heTN);
        tn.setNgayTN(ngayTN);
        tn.setLoaiTN(loaiTN);
        totNghiepRepository.save(tn);
    }
}
