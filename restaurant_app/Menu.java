import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Menu {
    private ArrayList<MenuItem> items;

    public Menu() {
        items = new ArrayList<>();
    }

    public void tambahItem(MenuItem item) {
        items.add(item);
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void tampilkanSemuaMenu() {
        if (items.isEmpty()) {
            System.out.println("Menu masih kosong.");
            return;
        }
        System.out.println("===== DAFTAR MENU =====");
        for (int i = 0; i < items.size(); i++) {
            System.out.print((i+1) + ". ");
            items.get(i).tampilMenu();
        }
    }

    public MenuItem cariByIndex(int index) throws IndexOutOfBoundsException {
        return items.get(index);
    }

    public int ukuran() {
        return items.size();
    }

    // Simpel format file: tipe;nama;harga;kategori;extra
    public void simpanKeFile(String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (MenuItem m : items) {
                bw.write(m.toString());
                bw.newLine();
            }
        }
    }

    public void loadDariFile(String path) throws IOException {
        items.clear();
        File f = new File(path);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(";");
                if (p.length < 5) continue;
                String tipe = p[0];
                String nama = p[1];
                double harga = Double.parseDouble(p[2]);
                String kategori = p[3];
                String extra = p[4];
                switch (tipe) {
                    case "Makanan":
                        items.add(new Makanan(nama, harga, kategori, extra));
                        break;
                    case "Minuman":
                        items.add(new Minuman(nama, harga, kategori, extra));
                        break;
                    case "Diskon" :
                        double d = 0.0;
                        try { d = Double.parseDouble(extra); } catch (NumberFormatException e) {}
                        items.add(new Diskon(nama, harga, kategori, d));
                        break;
                }
            }
        }
    }
}
