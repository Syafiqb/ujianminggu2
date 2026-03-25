package com.minggu2.oop;

import java.util.Objects;

public class Karyawan {
    private String nama;
    private String jabatan;
    private double gajiPokok;

    // Konstruktor
    public Karyawan(String nama, String jabatan, double gajiPokok) {
        this.nama = nama;
        this.jabatan = jabatan;
        this.gajiPokok = gajiPokok;
    }

    // Getter (opsional untuk testing)
    public String getNama() { return nama; }
    public String getJabatan() { return jabatan; }
    public double getGajiPokok() { return gajiPokok; }

    // Menghitung total gaji + tunjangan jabatan
    public double hitungGajiTotal() {
        double tunjangan;
        switch (jabatan.toLowerCase()) {
            case "manager":
                tunjangan = 5_000_000;
                break;
            case "staff":
                tunjangan = 2_000_000;
                break;
            default:
                tunjangan = 0;
        }
        return gajiPokok + tunjangan;
    }

    // Menaikkan gaji pokok berdasarkan persentase (misal: 10 berarti +10%)
    public void updateGaji(double persentase) {
        if (persentase > 0) {
            this.gajiPokok += this.gajiPokok * (persentase / 100);
        }
        // Jika persentase <= 0, tidak ada perubahan (bisa juga dianggap tidak valid)
    }

    // Override equals untuk memudahkan pengujian (opsional)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Karyawan karyawan = (Karyawan) o;
        return Double.compare(karyawan.gajiPokok, gajiPokok) == 0 &&
                Objects.equals(nama, karyawan.nama) &&
                Objects.equals(jabatan, karyawan.jabatan);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nama, jabatan, gajiPokok);
    }
}
