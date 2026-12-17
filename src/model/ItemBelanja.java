package model;

public class ItemBelanja {
    private final String namaItem;
    private final double harga;
    private final int qty;

    public ItemBelanja(String namaItem, double harga, int qty) {
        this.namaItem = namaItem;
        this.harga = harga;
        this.qty = qty;
    }

    public String getNamaItem() { return namaItem; }
    public double getHarga()    { return harga; }
    public int getQty()         { return qty; }
    public double getSubtotal() { return harga * qty; }
}
