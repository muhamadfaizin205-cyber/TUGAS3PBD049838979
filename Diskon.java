/**
 * Kelas Diskon
 * Subkelas dari MenuItem untuk item diskon.
 * Konsep: INHERITANCE + POLYMORPHISM
 */
public class Diskon extends MenuItem {

    private double persenDiskon;

    public Diskon(String nama, double persenDiskon) {
        super(nama, 0, "Diskon");
        this.persenDiskon = persenDiskon;
    }

    public double getPersenDiskon()              { return persenDiskon; }
    public void   setPersenDiskon(double persen) { this.persenDiskon = persen; }

    @Override
    public double getHargaAkhir() {
        return 0;
    }

    @Override
    public void tampilMenu() {
        System.out.println(getNama() + " - Diskon " + persenDiskon + "%");
    }

    @Override
    public String toFileString() {
        return "DISKON|" + getNama() + "|0|Diskon|" + persenDiskon;
    }
}