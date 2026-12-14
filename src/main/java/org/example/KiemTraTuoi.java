package org.example;

public class KiemTraTuoi {
    public boolean kiemTra(int tuoi) {
        if (tuoi < 18 || tuoi > 60)
            throw new IllegalArgumentException("tuoi khong hop le");
        return true;
    }
}
