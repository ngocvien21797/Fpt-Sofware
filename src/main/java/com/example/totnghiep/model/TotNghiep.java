package com.example.totnghiep.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "TOT_NGHIEP")
public class TotNghiep {

    @EmbeddedId
    private TotNghiepId id;

    @Column(name = "HeTN")
    private String heTN;

    @Column(name = "NgayTN")
    private LocalDate ngayTN;

    @Column(name = "LoaiTN")
    private String loaiTN;

    public TotNghiep() {}

    public TotNghiepId getId() {
        return id;
    }

    public void setId(TotNghiepId id) {
        this.id = id;
    }

    public String getHeTN() {
        return heTN;
    }

    public void setHeTN(String heTN) {
        this.heTN = heTN;
    }

    public LocalDate getNgayTN() {
        return ngayTN;
    }

    public void setNgayTN(LocalDate ngayTN) {
        this.ngayTN = ngayTN;
    }

    public String getLoaiTN() {
        return loaiTN;
    }

    public void setLoaiTN(String loaiTN) {
        this.loaiTN = loaiTN;
    }
}
