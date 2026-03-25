package com.minggu2.oop;

import org.testng.Assert;
import org.testng.annotations.Test;

public class KaryawanTest {

    @Test
    public void testHitungGajiTotalManager() {
        Karyawan karyawan = new Karyawan("Andi", "Manager", 10_000_000);
        double expected = 10_000_000 + 5_000_000;
        Assert.assertEquals(karyawan.hitungGajiTotal(), expected, 0.001, "Gaji total manager salah");
    }

    @Test
    public void testHitungGajiTotalStaff() {
        Karyawan karyawan = new Karyawan("Budi", "Staff", 5_000_000);
        double expected = 5_000_000 + 2_000_000;
        Assert.assertEquals(karyawan.hitungGajiTotal(), expected, 0.001, "Gaji total staff salah");
    }

    @Test
    public void testHitungGajiTotalLainnya() {
        Karyawan karyawan = new Karyawan("Citra", "Magang", 3_000_000);
        double expected = 3_000_000; // tunjangan 0
        Assert.assertEquals(karyawan.hitungGajiTotal(), expected, 0.001, "Gaji total lainnya salah");
    }

    @Test
    public void testUpdateGajiPositif() {
        Karyawan karyawan = new Karyawan("Dedi", "Staff", 4_000_000);
        karyawan.updateGaji(10); // naik 10%
        double expected = 4_000_000 * 1.10;
        Assert.assertEquals(karyawan.getGajiPokok(), expected, 0.001, "Update gaji 10% salah");
    }

    @Test
    public void testUpdateGajiNol() {
        Karyawan karyawan = new Karyawan("Eka", "Manager", 8_000_000);
        karyawan.updateGaji(0);
        Assert.assertEquals(karyawan.getGajiPokok(), 8_000_000, 0.001, "Gaji tidak boleh berubah jika persentase 0");
    }

    @Test
    public void testUpdateGajiNegatif() {
        Karyawan karyawan = new Karyawan("Fani", "Staff", 6_000_000);
        karyawan.updateGaji(-5); // seharusnya tidak berubah
        Assert.assertEquals(karyawan.getGajiPokok(), 6_000_000, 0.001,
                "Gaji tidak boleh turun jika persentase negatif");
    }
}
