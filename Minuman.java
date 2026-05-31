/**
 * Kelas Minuman
 * Subkelas dari MenuItem untuk item minuman.
 * Konsep: INHERITANCE + POLYMORPHISM
 */
public class Minuman extends MenuItem {

    private String jenisMinuman; // contoh: "Panas", "Dingin", "Jus"

    // Constructor
    public Minuman(String nama, double harga, String kategori, String jenisMinuman) {
        super(nama, harga, kategori); // memanggil constructor MenuItem
        this.jenisMinuman = jenisMinuman;
    }

    // Getter & Setter
    public String getJenisMinuman()             { return jenisMinuman; }
    public void   setJenisMinuman(String jenis) { this.jenisMinuman = jenis; }

    @Override
    public void tampilMenu() {
        System.out.println(getNama() + " - Rp" + getHarga() + " (" + getKategori() + ")");
    }

    @Override
    public String toFileString() {
        // Format: MINUMAN|nama|harga|kategori|jenisMinuman
        return "MINUMAN|" + getNama() + "|" + getHarga()
                + "|" + getKategori() + "|" + jenisMinuman;
    }
}