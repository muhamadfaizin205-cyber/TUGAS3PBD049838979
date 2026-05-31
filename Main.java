import java.util.Scanner;

/**
 * Kelas Main - Program Utama Sistem Manajemen Restoran
 * Konsep: Abstraksi, Inheritance, Encapsulation, Polymorphism, Exception, File I/O
 *
 * Kompilasi : javac *.java
 * Jalankan  : java Main
 */
public class Main {

    private static final String FILE_MENU = "menu.txt";
    private static final Menu   menu      = new Menu();

    private static Scanner sc      = null; // diinisialisasi via try-with-resources
    private static Pesanan pesanan = null;

    // =========================================================================
    //  MAIN
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==== APLIKASI RESTORAN ====");

        // try-with-resources: Scanner otomatis ditutup saat program selesai
        try (Scanner scanner = new Scanner(System.in)) {
            sc = scanner;

            menu.muatDariFile(FILE_MENU);

            int pilihan;
            do {
                tampilMenuUtama();
                pilihan = inputInt("Pilihan Anda: ");

                switch (pilihan) {
                    case 1 -> tambahItemMenu();
                    case 2 -> menu.tampilkan();
                    case 3 -> buatPesanan();
                    case 4 -> tampilkanStrukPesanan();
                    case 5 -> menu.simpanKeFile(FILE_MENU);
                    case 6 -> {
                        menu.simpanKeFile(FILE_MENU);
                        System.out.println("Menu telah disimpan. Sampai jumpa!");
                    }
                    default -> System.out.println("Pilihan tidak valid! Masukkan angka 1-6.");
                }
            } while (pilihan != 6);
        }
    }

    // =========================================================================
    //  TAMPIL MENU UTAMA
    // =========================================================================
    static void tampilMenuUtama() {
        System.out.println("\n==== APLIKASI RESTORAN ====");
        System.out.println("1. Tambah Item Menu");
        System.out.println("2. Tampilkan Menu");
        System.out.println("3. Buat Pesanan");
        System.out.println("4. Tampilkan Struk Pesanan");
        System.out.println("5. Simpan Menu ke File");
        System.out.println("6. Keluar");
    }

    // =========================================================================
    //  TAMBAH ITEM MENU
    // =========================================================================
    static void tambahItemMenu() {
        System.out.println("\n==== TAMBAH ITEM MENU ====");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon");

        int tipe = inputInt("Pilih tipe item (1-3): ");
        if (tipe < 1 || tipe > 3) {
            System.out.println("Tipe tidak valid!");
            return;
        }

        if (tipe == 3) {
            String nama   = inputStr("Nama: ");
            double persen = inputDouble("Persen diskon: ");
            menu.tambahItem(new Diskon(nama, persen));
            return;
        }

        String nama  = inputStr("Nama item      : ");
        double harga = inputDouble("Harga (Rp)     : ");

        switch (tipe) {
            case 1 -> menu.tambahItem(new Makanan(nama, harga, "Makanan", ""));
            case 2 -> menu.tambahItem(new Minuman(nama, harga, "Minuman", ""));
        }
    }

    // =========================================================================
    //  BUAT PESANAN
    // =========================================================================
    static void buatPesanan() {
        if (menu.getSize() == 0) {
            System.out.println("Menu masih kosong! Tambahkan item terlebih dahulu.");
            return;
        }

        System.out.println("\n==== BUAT PESANAN ====");
        String namaPelanggan = inputStr("Nama pelanggan : ");
        pesanan = new Pesanan(namaPelanggan);

        System.out.println("Pilih item pesanan (masukkan 0 jika selesai):");

        // Loop pilih makanan & minuman (Diskon tidak muncul di sini)
        while (true) {
            menu.tampilkan();
            System.out.println("0. Selesai memesan");

            int nomor = inputInt("Nomor item     : ");
            if (nomor == 0) break;

            try {
                MenuItem itemDipilih = menu.getItem(nomor - 1);

                if (itemDipilih instanceof Diskon) {
                    System.out.println("Pilih makanan/minuman terlebih dahulu. Diskon akan ditawarkan setelah selesai.");
                    continue;
                }

                int jumlah = inputInt("Jumlah         : ");
                if (jumlah <= 0) {
                    System.out.println("Jumlah harus lebih dari 0!");
                    continue;
                }
                pesanan.tambahItem(itemDipilih, jumlah);

            } catch (Exception e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }

        if (pesanan.getJumlahBaris() == 0) {
            System.out.println("Tidak ada item yang dipesan.");
            pesanan = null;
            return;
        }

        // Setelah selesai pesan, otomatis tawarkan diskon yang tersedia
        java.util.ArrayList<Diskon> daftarDiskon = menu.getDaftarDiskon();
        if (!daftarDiskon.isEmpty()) {
            System.out.println("--- DISKON TERSEDIA ---");
            for (int i = 0; i < daftarDiskon.size(); i++) {
                System.out.println((i + 1) + ". " + daftarDiskon.get(i).getNama()
                        + " - Diskon " + daftarDiskon.get(i).getPersenDiskon() + "%");
            }
            System.out.println("0. Tidak pakai diskon");

            int pilihanDiskon = inputInt("Pilih diskon (0 jika tidak): ");
            if (pilihanDiskon > 0 && pilihanDiskon <= daftarDiskon.size()) {
                Diskon diskonDipilih = daftarDiskon.get(pilihanDiskon - 1);
                pesanan.tambahItem(diskonDipilih, 1);
                System.out.println("Diskon " + diskonDipilih.getPersenDiskon() + "% diterapkan!");
            }
        }

        System.out.println("Pesanan berhasil dibuat! Pilih menu 4 untuk melihat struk.");
    }

    // =========================================================================
    //  TAMPILKAN STRUK PESANAN
    // =========================================================================
    static void tampilkanStrukPesanan() {
        System.out.println("\n==== TAMPILKAN STRUK PESANAN ====");

        if (pesanan == null || pesanan.getJumlahBaris() == 0) {
            System.out.println("Belum ada pesanan! Silakan buat pesanan terlebih dahulu (menu 3).");
            return;
        }

        pesanan.tampilStruk();

        String simpan = inputStr("Simpan struk ke file? (y/n): ");
        if (simpan.equalsIgnoreCase("y")) {
            pesanan.simpanStruk();
        }
    }

    // =========================================================================
    //  HELPER INPUT
    // =========================================================================
    static int inputInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat!");
            }
        }
    }

    static double inputDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }

    static String inputStr(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}