/**
 * Kelas Abstrak MenuItem
 * Kelas dasar untuk semua item menu restoran.
 * Konsep: ABSTRAKSI + ENCAPSULATION
 */
public abstract class MenuItem {

    // Atribut private → Encapsulation
    private String nama;
    private double harga;
    private String kategori;

    // Constructor
    public MenuItem(String nama, double harga, String kategori) {
        this.nama     = nama;
        this.harga    = harga;
        this.kategori = kategori;
    }

    // Getter
    public String getNama()     { return nama; }
    public double getHarga()    { return harga; }
    public String getKategori() { return kategori; }

    // Setter
    public void setNama(String nama)         { this.nama = nama; }
    public void setHarga(double harga)       { this.harga = harga; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    /**
     * Harga akhir setelah diskon.
     * Default: harga asli (tanpa potongan).
     * Di-override oleh kelas Diskon.
     */
    public double getHargaAkhir() {
        return harga;
    }

    /**
     * Metode abstrak → wajib diimplementasikan tiap subkelas (Polymorphism).
     */
    public abstract void tampilMenu();

    /**
     * Metode abstrak → format data untuk disimpan ke file.
     */
    public abstract String toFileString();
}
