public class Diskon extends  MenuItem{
    private double diskon;

    public Diskon(String nama, double harga, String kategori, double diskon) {
        super(nama, harga, kategori);
        this.diskon = diskon;
    }

    public double getDiskon() {
        return diskon;
    }

    public void setDiskon(double diskon) {
        this.diskon = diskon;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[Diskon]" + getNama() + " - Diskon " + (int)(diskon*100) + "% | Harga dasar Rp" + String.format("%.2f", getHarga()));
    }

    @Override
    public String toString() {
        return "Diskon;" + getNama() + ";" + getHarga() + ";" +getKategori() + diskon;
    }
    
}
