package com.minggu2.oop;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.List;
import org.testng.Assert;

public class DivisiTest {

    private Divisi divisi;
    private Karyawan karyawan1, karyawan2;

    @BeforeMethod
    public void setUp() {
        divisi = new Divisi("IT");
        karyawan1 = new Karyawan("Gita", "Manager", 12_000_000);
        karyawan2 = new Karyawan("Hendra", "Staff", 7_000_000);
    }

    @Test
    public void testTambahKaryawan() {
        divisi.tambahKaryawan(karyawan1);
        List<Karyawan> daftar = divisi.getDaftarKaryawan();
        Assert.assertTrue(daftar.contains(karyawan1), "Karyawan harus ada dalam daftar");
        Assert.assertEquals(daftar.size(), 1, "Jumlah karyawan harus 1");
    }

    @Test
    public void testTambahKaryawanNull() {
        divisi.tambahKaryawan(null);
        Assert.assertEquals(divisi.getJumlahKaryawan(), 0, "Menambah null tidak boleh mengubah jumlah");
    }

    @Test
    public void testGetJumlahKaryawan() {
        Assert.assertEquals(divisi.getJumlahKaryawan(), 0, "Divisi baru harus kosong");
        divisi.tambahKaryawan(karyawan1);
        Assert.assertEquals(divisi.getJumlahKaryawan(), 1);
        divisi.tambahKaryawan(karyawan2);
        Assert.assertEquals(divisi.getJumlahKaryawan(), 2);
    }

    @Test
    public void testGetNamaDivisi() {
        Assert.assertEquals(divisi.getNamaDivisi(), "IT");
    }
}