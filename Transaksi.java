// File: Transaksi.java
public class Transaksi {
    private String id;
    private String tipe; // "IN" (Pemasukan) atau "OUT" (Pengeluaran)
    private String deskripsi;
    private double jumlah;
    private String tanggal;

    // Constructor
    public Transaksi(String id, String tipe, String deskripsi, double jumlah, String tanggal) {
        this.id = id;
        this.tipe = tipe;
        this.deskripsi = deskripsi;
        this.jumlah = jumlah;
        this.tanggal = tanggal;
    }

    // Getters and Setters (essential for READ and UPDATE/RENAME)
    public String getId() { return id; }
    public String getTipe() { return tipe; }
    public String getDeskripsi() { return deskripsi; }
    public double getJumlah() { return jumlah; }
    public String getTanggal() { return tanggal; }

    // Setters for UPDATE/RENAME function
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
    public void setJumlah(double jumlah) { this.jumlah = jumlah; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
}