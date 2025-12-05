package laundry.sistem;

import laundry.display.Display;
import laundry.layanan.Layanan;
import laundry.transaksi.Transaksi;
import laundry.pelanggan.Pelanggan;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SistemLaundry implements Display {
    private List<Pelanggan> pelangganList = new ArrayList<>();
    private List<Layanan> layananList = new ArrayList<>();
    private List<Transaksi> transaksiList = new ArrayList<>();

    public void tambahData(Object obj) {
        if (obj instanceof Pelanggan) {
            pelangganList.add((Pelanggan) obj);
        } else if (obj instanceof Layanan) {
            layananList.add((Layanan) obj);
        } else if (obj instanceof Transaksi) {
            transaksiList.add((Transaksi) obj);
        }
    }

    public Transaksi prosesTransaksi(Pelanggan pelanggan, Layanan layanan, Date tanggal) {
        Transaksi.DetailTransaksi detail = new Transaksi.DetailTransaksi(layanan.getHarga(), new Date());
        Transaksi newTransaksi = new Transaksi(
            "TRX" + String.format("%04d", transaksiList.size() + 1),  tanggal, pelanggan, layanan, detail
        );
        transaksiList.add(newTransaksi);
        return newTransaksi;
    }
    
    public void printInfoDisplay(Display d) {
        d.printDetail();
    }

    @Override
    public String getInfo() {
        return "Sistem Laundry - Transaksi: " + transaksiList.size() + ", Pelanggan: " + pelangganList.size();
    }

    @Override
    public void printDetail() {
        System.out.println("--- Detail Sistem Laundry ---");
        System.out.println(getInfo());
    }
}