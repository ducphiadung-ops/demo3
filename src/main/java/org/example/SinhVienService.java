package org.example;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    List<SinhVien> dsSinhVien = new ArrayList<>();

    public boolean themSinhVien(SinhVien sv) {
        if(sv.getDiemTrungBinh() < 0 || sv.getDiemTrungBinh() > 10)
            throw new IllegalArgumentException("diem khong hop le");
        if(sv.getTenSv() == null || sv.getTenSv().trim().isEmpty())
            throw new IllegalArgumentException("ten khong duoc de trong");
        for(SinhVien loc : dsSinhVien){
            if(loc.getMaSV().equals(sv.getMaSV()))
                throw new IllegalArgumentException("ma sinh vien da ton tai");
        }
        dsSinhVien.add(sv);
        return true;
    }

    public boolean suaSinhVien(String id, Float diemMoi) {
        for(SinhVien sv : dsSinhVien){
            if(sv.getMaSV().equals(id)){
               if(diemMoi < 0 || diemMoi > 10)
                   throw new IllegalArgumentException("diem nam trong khoang 0-10");
               sv.setDiemTrungBinh(diemMoi);
               return true;
            }
        }
        throw new IllegalArgumentException("khong tim thay sinh vien voi id: " + id);
    }
}
