import java.util.ArrayList;
import java.util.List;

// File: ManajemenKeuangan.java
public class ManajemenKeuangan {
    
    // Database Simulasi
    private List<Transaksi> daftarTransaksi;

    public ManajemenKeuangan() {
        this.daftarTransaksi = new ArrayList<>();
        // Data inisialisasi yang akan tampil di HTML
        daftarTransaksi.add(new Transaksi("T001", "IN", "Gaji Bulanan", 5500000.0, "25-11-2025"));
        daftarTransaksi.add(new Transaksi("T002", "OUT", "Cicilan Sewa Rumah", 1500000.0, "01-12-2025"));
        daftarTransaksi.add(new Transaksi("T003", "OUT", "Belanja Mingguan", 800000.0, "03-12-2025"));
    }

    // FUNGSI CREATE (Tambah)
    public void tambahTransaksi(String id, String tipe, String deskripsi, double jumlah, String tanggal) {
        // Logika bisnis Java
        System.out.println("JAVA BACKEND: Transaksi " + id + " (TAMBAH) berhasil diproses.");
        // daftarTransaksi.add(new Transaksi(id, tipe, deskripsi, jumlah, tanggal));
    }
    
    // FUNGSI READ (Lihat Detail)
    public Transaksi getDetailTransaksi(String id) {
        // Logika bisnis Java
        System.out.println("JAVA BACKEND: Permintaan DETAIL transaksi " + id + " diproses.");
        // Logika find dan return object
        return null;
    }

    // FUNGSI UPDATE/RENAME (Ubah)
    public boolean ubahTransaksi(String id, String deskripsiBaru, double jumlahBaru) {
        // Logika bisnis Java
        System.out.println("JAVA BACKEND: Permintaan UBAH transaksi " + id + " menjadi '" + deskripsiBaru + "' diproses.");
        // Logika find dan update object
        return true;
    }

    // FUNGSI DELETE (Hapus)
    public boolean hapusTransaksi(String id) {
        // Logika bisnis Java
        System.out.println("JAVA BACKEND: Transaksi " + id + " (HAPUS) berhasil dieksekusi.");
        // Logika find dan remove object
        return true;
    }
    
    // ... (Getters and main method for testing) ...
}