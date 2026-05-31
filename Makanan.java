/**
 * Kelas Makanan
 * Subkelas dari MenuItem untuk item makanan.
 * Konsep: INHERITANCE + POLYMORPHISM
 */
public class Makanan extends MenuItem {

    private String jenisMakanan; // contoh: "Lokal", "Western", "Asian"

    // Constructor
    public Makanan(String nama, double harga, String kategori, String jenisMakanan) {
        super(nama, harga, kategori); // memanggil constructor MenuItem
        this.jenisMakanan = jenisMakanan;
    }

    // Getter & Setter
    public String getJenisMakanan()             { return jenisMakanan; }
    public void   setJenisMakanan(String jenis) { this.jenisMakanan = jenis; }

    @Override
    public void tampilMenu() {
        System.out.println(getNama() + " - Rp" + getHarga() + " (" + getKategori() + ")");
    }

    @Override
    public String toFileString() {
        // Format: MAKANAN|nama|harga|kategori|jenisMakanan
        return "MAKANAN|" + getNama() + "|" + getHarga()
                + "|" + getKategori() + "|" + jenisMakanan;
    }
}