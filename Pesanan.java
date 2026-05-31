import java.util.ArrayList;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Kelas Pesanan
 * Mencatat dan memproses pesanan pelanggan menggunakan ArrayList<PesananItem>.
 * Konsep: ENCAPSULATION + File I/O
 */
public class Pesanan {

    private final String                 namaPelanggan;
    private final ArrayList<PesananItem> daftarPesanan;

    public Pesanan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
        this.daftarPesanan  = new ArrayList<>();
    }

    public String getNamaPelanggan()          { return namaPelanggan; }
    public int    getJumlahBaris()            { return daftarPesanan.size(); }
    public ArrayList<PesananItem> getDaftar() { return daftarPesanan; }

    /** Tambah item ke pesanan. */
    public void tambahItem(MenuItem menuItem, int jumlah) {
        for (PesananItem pi : daftarPesanan) {
            if (pi.getMenuItem().getNama().equalsIgnoreCase(menuItem.getNama())) {
                int jumlahBaru = pi.getJumlah() + jumlah;
                daftarPesanan.set(daftarPesanan.indexOf(pi), new PesananItem(menuItem, jumlahBaru));
                System.out.println("[+] " + menuItem.getNama() + " jumlah diperbarui jadi " + jumlahBaru);
                return;
            }
        }
        daftarPesanan.add(new PesananItem(menuItem, jumlah));
        System.out.println("[+] " + menuItem.getNama() + " ditambahkan ke pesanan.");
    }

    /**
     * Hitung total: jumlahkan makanan/minuman, lalu kurangi % diskon.
     */
    public double hitungTotal() {
        double subtotal = 0;
        for (PesananItem pi : daftarPesanan) {
            if (!(pi.getMenuItem() instanceof Diskon)) {
                subtotal += pi.getSubtotal();
            }
        }
        for (PesananItem pi : daftarPesanan) {
            if (pi.getMenuItem() instanceof Diskon d) {
                subtotal -= subtotal * (d.getPersenDiskon() / 100.0);
            }
        }
        return subtotal;
    }

    /** Tampilkan struk di layar. */
    public void tampilStruk() {
        System.out.println(buatKontenStruk());
    }

    /** Simpan struk ke file teks. */
    public void simpanStruk() {
        String waktu    = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String namaFile = "struk_" + namaPelanggan.replaceAll("[^a-zA-Z0-9]", "_") + "_" + waktu + ".txt";

        try (PrintWriter pw = new PrintWriter(new FileWriter(namaFile))) {
            pw.print(buatKontenStruk());
            System.out.println("Struk berhasil disimpan!");
        } catch (IOException e) {
            System.out.println("[ERROR] Gagal menyimpan struk: " + e.getMessage());
        }
    }

    /** Bangun konten struk sesuai format contoh. */
    private String buatKontenStruk() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== STRUK PESANAN ===\n");
        sb.append("Pelanggan: ").append(namaPelanggan).append("\n");

        // Hitung subtotal makanan/minuman (sebelum diskon) untuk baris "Diskon: X%"
        double subtotalSebelumDiskon = 0;
        for (PesananItem pi : daftarPesanan) {
            if (!(pi.getMenuItem() instanceof Diskon)) {
                subtotalSebelumDiskon += pi.getSubtotal();
            }
        }

        // Tampilkan semua item bernomor
        int no = 1;
        for (PesananItem pi : daftarPesanan) {
            sb.append(no++).append(". ")
              .append(pi.getMenuItem().getNama())
              .append(" x").append(pi.getJumlah())
              .append(" =Rp").append(pi.getSubtotal())
              .append("\n");
        }

        // Tampilkan baris diskon jika ada
        for (PesananItem pi : daftarPesanan) {
            if (pi.getMenuItem() instanceof Diskon d) {
                double potongan = subtotalSebelumDiskon * d.getPersenDiskon() / 100.0;
                sb.append("Diskon: ").append(d.getPersenDiskon())
                  .append("% (-Rp").append(potongan).append(")\n");
            }
        }

        sb.append("TOTAL BAYAR: Rp").append(hitungTotal()).append("\n");

        return sb.toString();
    }
}