package com.example.thithulan2.phan1;

public class kiemTraHocLuc {
    public String hocLuc(float diem) {
        if (diem < 0 || diem > 10) throw new IllegalArgumentException("Diem phai nam trong khoang 0 - 10");
        if (diem >= 9.0 )return "xuat xac";
        if (diem >= 7.0 ) return "gioi";
        if (diem >= 5.0 ) return "trung binh";
        return "yeu";
    }
}
