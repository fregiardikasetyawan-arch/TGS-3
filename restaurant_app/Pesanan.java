import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Pesanan {
    private ArrayList<MenuItem> pesanan;

    public Pesanan() {
        pesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        pesanan.add(item);
    }

    public double hitungTotal() {
        double total = 0.0;
        double diskonPercent = 0.0;
        for (MenuItem m : pesanan) {
            if (m instanceof Diskon) {
                diskonPercent += ((Diskon) m).getDiskon();
            } else {
                total += m.getHarga();
            }
        }
        if (diskonPercent > 0) {
            total = total - (total * diskonPercent);
        }
        double pajak = total * 0.10;
        double pelayanan = 20000.0;
        return total + pajak + pelayanan;
    }

    public void tampilkanStruk() {
        System.out.println("===== STRUK PESANAN =====");
        for (MenuItem m : pesanan) {
            System.out.println(m.toString());
        }
        System.out.println("Total (sudah pajak & pelayanan jika ada): Rp " + String.format("%.2f", hitungTotal()));
    }

    public void simpanStrukKeFile(String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write("STRUK PESANAN\n");
            for (MenuItem m : pesanan) {
                bw.write(m.toString());
                bw.newLine();
            }
            bw.write("Total: Rp " + String.format("%.2f", hitungTotal()));
            bw.newLine();
        }
    }
}