package com.example.totnghiep.model;

import jakarta.persistence.*;

@Entity
@Table(name = "NGANH")
public class Nganh {

    @Id
    @Column(name = "MaNganh")
    private String maNganh;

    @Column(name = "TenNganh")
    private String tenNganh;

    @Column(name = "LoaiNganh")
    private String loaiNganh;

    public Nganh() {}

    public String getMaNganh() {
        return maNganh;
    }

    public void setMaNganh(String maNganh) {
        this.maNganh = maNganh;
    }

    public String getTenNganh() {
        return tenNganh;
    }

    public void setTenNganh(String tenNganh) {
        this.tenNganh = tenNganh;
    }

    public String getLoaiNganh() {
        return loaiNganh;
    }

    public void setLoaiNganh(String loaiNganh) {
        this.loaiNganh = loaiNganh;
    }
}
