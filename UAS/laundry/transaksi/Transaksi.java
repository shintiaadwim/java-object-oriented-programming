package laundry.transaksi;

import laundry.display.Display;
import laundry.layanan.Layanan;
import laundry.pelanggan.Pelanggan;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Transaksi implements Display {
    private String idTransaksi;
    private Date tglTransaksi;
    private Pelanggan pelanggan;
    private Layanan layanan;
    private DetailTransaksi detail;

    public Transaksi(String idTransaksi, Date tglTransaksi, Pelanggan pelanggan, Layanan layanan, DetailTransaksi detail) {
        this.idTransaksi = idTransaksi;
        this.tglTransaksi = tglTransaksi;
        this.pelanggan = pelanggan;
        this.layanan = layanan;
        this.detail = detail;
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }
    public String getTransaksi() {
        return "ID Transaksi: " + idTransaksi;
    }

    public static class DetailTransaksi implements Display {
        private double totalHarga;
        private Date tglAmbil;

        public DetailTransaksi(double totalHarga, Date tglAmbil) {
            this.totalHarga = totalHarga;
            this.tglAmbil = tglAmbil;
        }

        @Override
        public String getInfo() {
            return
            "Total Harga : Rp " + totalHarga + "\n" +
            "Tgl. Ambil  : " + tglAmbil.toString();
        }

        @Override
        public void printDetail() {
            System.out.println(getInfo());
        }
    }

    private String getTglTransaksiFormatted() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy, HH:mm");
        return sdf.format(this.tglTransaksi);
    }

    @Override
    public String getInfo() {
        return String.format(
            "ID Transaksi   : %s\n" + 
            "Tgl. Transaksi : %s", 
            this.idTransaksi, this.getTglTransaksiFormatted()
        );
    }

    @Override
    public void printDetail() {
        System.out.println(getInfo());
        System.out.println("\n");
        System.out.println("### DETAIL PELANGGAN");
        pelanggan.printDetail();
        System.out.println("\n");
        System.out.println("### DETAIL LAYANAN");
        layanan.printDetail();
        System.out.println("\n");
        System.out.println("### TOTAL BIAYA");
        detail.printDetail();
        System.out.println("\n");
    }
}