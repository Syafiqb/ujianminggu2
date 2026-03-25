package com.minggu2.oop;

import java.util.ArrayList;
import java.util.List;

public class Divisi {
    private String namaDivisi;
    private List<Karyawan> daftarKaryawan;

    public Divisi(String namaDivisi) {
        this.namaDivisi = namaDivisi;
        this.daftarKaryawan = new ArrayList<>();
    }

    public String getNamaDivisi() { return namaDivisi; }
    public List<Karyawan> getDaftarKaryawan() { return daftarKaryawan; }

    public void tambahKaryawan(Karyawan karyawan) {
        if (karyawan != null) {
            daftarKaryawan.add(karyawan);
        }
    }

    public int getJumlahKaryawan() {
        return daftarKaryawan.size();
    }
}
