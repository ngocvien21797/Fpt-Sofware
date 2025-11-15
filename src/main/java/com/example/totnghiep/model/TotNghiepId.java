package com.example.totnghiep.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class TotNghiepId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "SoCMND")
    private String soCmnd;

    @Column(name = "MaTruong")
    private String maTruong;

    @Column(name = "MaNganh")
    private String maNganh;

    public TotNghiepId() {}

    public TotNghiepId(String soCmnd, String maTruong, String maNganh) {
        this.soCmnd = soCmnd;
        this.maTruong = maTruong;
        this.maNganh = maNganh;
    }

    public String getSoCmnd() {
        return soCmnd;
    }

    public void setSoCmnd(String soCmnd) {
        this.soCmnd = soCmnd;
    }

    public String getMaTruong() {
        return maTruong;
    }

    public void setMaTruong(String maTruong) {
        this.maTruong = maTruong;
    }

    public String getMaNganh() {
        return maNganh;
    }

    public void setMaNganh(String maNganh) {
        this.maNganh = maNganh;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TotNghiepId that)) return false;
        return Objects.equals(soCmnd, that.soCmnd)
                && Objects.equals(maTruong, that.maTruong)
                && Objects.equals(maNganh, that.maNganh);
    }

    @Override
    public int hashCode() {
        return Objects.hash(soCmnd, maTruong, maNganh);
    }
}
