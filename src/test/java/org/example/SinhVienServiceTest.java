package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    SinhVienService sinhVienService;
    @BeforeEach
    public void SetUp(){
        sinhVienService = new SinhVienService();
    }

    @Test
    public void HL_Bien0(){
    SinhVien sv = new SinhVien("SV001", "Nam", 18, 8, 1, "CNTT");
    sinhVienService.themSinhVien(sv);
    assertTrue(sinhVienService.suaSinhVien("SV001", 0f));
    }
    @Test
    public void HL_Bien10(){
        SinhVien sv = new SinhVien("SV001", "Nam", 18, 8, 1, "CNTT");
        sinhVienService.themSinhVien(sv);
        assertTrue(sinhVienService.suaSinhVien("SV001", 10f));
    }

    @Test
    public void HL_Bien9(){
        SinhVien sv = new SinhVien("SV001", "Nam", 18, 8, 1, "CNTT");
        sinhVienService.themSinhVien(sv);
        assertTrue(sinhVienService.suaSinhVien("SV001", 9f));
    }
    @Test
    public void HL_TuongDuong(){
        SinhVien sv = new SinhVien("SV001", "Nam", 18, 8, 1, "CNTT");
        sinhVienService.themSinhVien(sv);
        assertTrue(sinhVienService.suaSinhVien("SV001", 9f));
    }

    @Test
    public void KHL_BienAm(){
        SinhVien sv = new SinhVien("SV001", "Nam", 18, 8, 1, "CNTT");
        sinhVienService.themSinhVien(sv);
        assertThrows(IllegalArgumentException.class, () -> sinhVienService.suaSinhVien("SV001", -1f));
    }

    @Test
    public void KHL_Bien11(){
        SinhVien sv = new SinhVien("SV001", "Nam", 18, 8, 1, "CNTT");
        sinhVienService.themSinhVien(sv);
        assertThrows(IllegalArgumentException.class, () -> sinhVienService.suaSinhVien("SV001", 11f));
    }

}