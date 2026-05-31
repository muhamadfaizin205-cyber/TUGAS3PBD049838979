/**
 * Kelas PesananItem
 * Mewakili satu baris item dalam pesanan pelanggan.
 * Konsep: ENCAPSULATION
 */
public class PesananItem {

    private final MenuItem menuItem;  // final: tidak berubah setelah init
    private final int      jumlah;   // final: tidak berubah setelah init

    public PesananItem(MenuItem menuItem, int jumlah) {
        this.menuItem = menuItem;
        this.jumlah   = jumlah;
    }

    public MenuItem getMenuItem() { return menuItem; }
    public int      getJumlah()   { return jumlah; }

    /**
     * Subtotal item ini.
     * Diskon tidak punya harga sendiri — ditangani di Pesanan.hitungTotal().
     */
    public double getSubtotal() {
        if (menuItem instanceof Diskon) return 0;
        return menuItem.getHargaAkhir() * jumlah;
    }
}