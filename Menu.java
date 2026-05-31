import java.io.*;
import java.util.ArrayList;

/**
 * Kelas Menu
 * Mengelola seluruh daftar item menu restoran menggunakan ArrayList<MenuItem>.
 * Konsep: ENCAPSULATION + File I/O + Exception Handling
 */
public class Menu {

    private final ArrayList<MenuItem> daftarMenu; // final: referensi tidak berubah

    // Constructor
    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    // Getter
    public int getSize() { return daftarMenu.size(); }


    /** Mengembalikan daftar semua item bertipe Diskon. */
    public ArrayList<Diskon> getDaftarDiskon() {
        ArrayList<Diskon> hasil = new ArrayList<>();
        for (MenuItem item : daftarMenu) {
            if (item instanceof Diskon d) {
                hasil.add(d);
            }
        }
        return hasil;
    }

    // ── Operasi Dasar ─────────────────────────────────────────────────────────

    /** Menambahkan item baru ke daftar menu. */
    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
        System.out.printf("  [OK] '%s' berhasil ditambahkan ke menu.%n", item.getNama());
    }

    /** Menampilkan seluruh daftar menu. */
    public void tampilkan() {
        System.out.println("\n" + "=".repeat(62));
        System.out.printf("%38s%n", "MENU RESTORAN");
        System.out.println("=".repeat(62));

        if (daftarMenu.isEmpty()) {
            System.out.println("(Menu masih kosong — silakan tambahkan item dahulu)");
        } else {
            for (int i = 0; i < daftarMenu.size(); i++) {
                System.out.print((i + 1) + ". ");
                daftarMenu.get(i).tampilMenu(); // Polymorphism: tiap tipe tampil berbeda
            }
        }
        System.out.println("=".repeat(62));
    }

    /**
     * Mengambil item berdasarkan indeks (0-based).
     * Melempar Exception jika indeks tidak valid (Exception Handling).
     */
    public MenuItem getItem(int index) throws Exception {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new Exception(
                "Item nomor " + (index + 1) + " tidak ada dalam menu! "
                + "(Menu memiliki " + daftarMenu.size() + " item)"
            );
        }
        return daftarMenu.get(index);
    }

    // ── File I/O ──────────────────────────────────────────────────────────────

    /**
     * Menyimpan seluruh daftar menu ke file teks.
     * Format tiap baris: TIPE|nama|harga|kategori|atributTambahan
     */
    public void simpanKeFile(String namaFile) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(namaFile))) {
            for (MenuItem item : daftarMenu) {
                pw.println(item.toFileString());
            }
            System.out.printf("  [OK] %d item menu disimpan ke '%s'.%n",
                    daftarMenu.size(), namaFile);
        } catch (IOException e) {
            System.out.println("  [ERROR] Gagal menyimpan menu: " + e.getMessage());
        }
    }

    /**
     * Memuat daftar menu dari file teks.
     * Membaca baris per baris dan mem-parsing sesuai format TIPE|...
     */
    public void muatDariFile(String namaFile) {
        File file = new File(namaFile);
        if (!file.exists()) {
            System.out.printf("  [Info] File '%s' belum ada. Menu dimulai kosong.%n", namaFile);
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            int berhasil = 0;
            daftarMenu.clear();

            while ((baris = br.readLine()) != null) {
                baris = baris.trim();
                if (baris.isEmpty()) continue;

                String[] bag = baris.split("\\|");
                if (bag.length < 5) continue;

                try {
                    String tipe     = bag[0];
                    String nama     = bag[1];
                    double harga    = Double.parseDouble(bag[2]);
                    String kategori = bag[3];
                    String ekstra   = bag[4];

                    // Rule switch (Java 14+)
                    switch (tipe) {
                        case "MAKANAN" -> {
                            daftarMenu.add(new Makanan(nama, harga, kategori, ekstra));
                            berhasil++;
                        }
                        case "MINUMAN" -> {
                            daftarMenu.add(new Minuman(nama, harga, kategori, ekstra));
                            berhasil++;
                        }
                        case "DISKON" -> {
                            daftarMenu.add(new Diskon(nama, Double.parseDouble(ekstra)));
                            berhasil++;
                        }
                        default -> System.out.println("  [Peringatan] Tipe tidak dikenal: " + tipe);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("  [Peringatan] Gagal parsing baris: " + baris);
                }
            }
            System.out.printf("  [OK] %d item dimuat dari '%s'.%n", berhasil, namaFile);

        } catch (IOException e) {
            System.out.println("  [ERROR] Gagal membaca file: " + e.getMessage());
        }
    }
}