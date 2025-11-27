public class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga, String kategori, String jenisMinuman) {
        super(nama, harga, kategori);
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }

    public void setJenisMinuman(String jenisMinuman) {
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[Minuman]" + getNama() + " - " + jenisMinuman + " | Rp " + String.format("%.2f", getHarga()));
    }

    @Override
    public String toString() {
        return "Minuman;" + getNama() + ";" + getHarga() + ";" + getKategori() + ";" + jenisMinuman;
    }
}