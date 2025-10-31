package com.example.thithulan2.phan2;

import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    List<BaiHat> listBH = new ArrayList<>();

    BaiHat baiHat = new BaiHat("1", "DVC", "SonTung", 3.35f, "rock");

    List<BaiHat> getAll() {
        return listBH;
    }

    public void addBaiHat(BaiHat bh) {
        if (bh == null) throw new IllegalArgumentException("Bai hat is null");
        if (bh.getMa() == null || bh.getMa().trim().isEmpty()
        || bh.getTen() == null || bh.getTen().trim().isEmpty()
        || bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty()
        || bh.getThoiLuong() == null
        || bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()) throw new IllegalArgumentException("Cac truong khong duoc de trong");
        if (bh.getThoiLuong() < 2.00 || bh.getThoiLuong() > 5.59) throw new IllegalArgumentException("Thoi luong chi trong khoang 2.00 - 5.59");
        listBH.add(bh);
    }
}
