package com.example.thithulan2.phan1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class kiemTraHocLucTest {

    kiemTraHocLuc hocLuc;

    @BeforeEach
    void setUp() {
        hocLuc = new kiemTraHocLuc();
    }

    @Test
    public void tuongDuong_testHocLucXuatXac() {
        assertEquals("xuat xac", hocLuc.hocLuc(9.5f));
    }

    @Test
    public void tuongDuong_testHocLucGioi() {
        assertEquals("gioi", hocLuc.hocLuc(8.5f));
    }

    @Test
    public void tuongDuong_testHocLucTrungBinh() {
        assertEquals("trung binh", hocLuc.hocLuc(6.5f));
    }

    @Test
    public void tuongDuong_testHocLucYeu() {
        assertEquals("yeu", hocLuc.hocLuc(4.5f));
    }

    @Test
    public void tuongDuong_testFail() {
        assertThrows(IllegalArgumentException.class, () -> {
            hocLuc.hocLuc(-5.5f);
        });
    }

    @AfterEach
    void tearDown() {
        hocLuc = null;
    }
}