package com.example.thithulan2.phan2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {

    BaiHatService baiHatService;

    @BeforeEach
    void setUp() {
        baiHatService = new BaiHatService();
    }

    @Test
    public void tuongDuong_testAddHopLe() {
        baiHatService.addBaiHat(new BaiHat("2", "DVC", "SonTung", 2.35f, "rock"));
        assertEquals(1, baiHatService.getAll().size());
    }

    @Test
    public void tuongDuong_testAddKhongHopLe() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            baiHatService.addBaiHat(new BaiHat("2", "DVC", "SonTung", 1.35f, "rock"));
            assertEquals(1, baiHatService.getAll().size());
        });
        assertEquals("Thoi luong chi trong khoang 2.00 - 5.59", ex.getMessage());
    }

    @Test
    public void bienDuoi_testAddHopLe() {
        baiHatService.addBaiHat(new BaiHat("2", "DVC", "SonTung", 2.00f, "rock"));
        assertEquals(1, baiHatService.getAll().size());
    }

    @Test
    public void bienDuoi_testAddKhongHopLe() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            baiHatService.addBaiHat(new BaiHat("2", "DVC", "SonTung", 1.59f, "rock"));
            assertEquals(1, baiHatService.getAll().size());
        });
        assertEquals("Thoi luong chi trong khoang 2.00 - 5.59", ex.getMessage());
    }

    @Test
    public void bienTren_testAddHopLe() {
        baiHatService.addBaiHat(new BaiHat("2", "DVC", "SonTung", 5.58f, "rock"));
        assertEquals(1, baiHatService.getAll().size());
    }

    @Test
    public void bienTren_testAddKhongHopLe() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            baiHatService.addBaiHat(new BaiHat("2", "DVC", "SonTung", 5.60f, "rock"));
            assertEquals(1, baiHatService.getAll().size());
        });
        assertEquals("Thoi luong chi trong khoang 2.00 - 5.59", ex.getMessage());
    }



    @AfterEach
    void tearDown() {
        baiHatService = null;
    }
}