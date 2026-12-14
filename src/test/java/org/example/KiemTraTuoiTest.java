package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraTuoiTest {
    KiemTraTuoi kiemTraTuoi;

    @BeforeEach
    public void SetUp() {
        kiemTraTuoi = new KiemTraTuoi();
    }

    @Test
    public void HL_Bien18() {
        kiemTraTuoi.kiemTra(18);
    }

    @Test
    public void HL_Bien19() {
        kiemTraTuoi.kiemTra(19);
    }

    @Test
    public void HL_Bien60() {
        kiemTraTuoi.kiemTra(60);
    }

    @Test
    public void KHL_BienAm() {
        assertThrows(IllegalArgumentException.class, () -> kiemTraTuoi.kiemTra(-1));
    }

    @Test
    public void KHL_Bien17() {
        assertThrows(IllegalArgumentException.class, () -> kiemTraTuoi.kiemTra(17));
    }

    @Test
    public void KHL_Bien61() {
        assertThrows(IllegalArgumentException.class, () -> kiemTraTuoi.kiemTra(61));
    }
}