import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final String MENU_FILE = "menu.txt";
    private static final String STRUK_FILE = "last_struk.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();
        // load menu dari file jika ada
        try {
            menu.loadDariFile(MENU_FILE);
        } catch (IOException e) {
            System.out.println("Gagal load menu: " + e.getMessage());
        }

        boolean running = true;
        while (running) {
            System.out.println("\n=== APLIKASI RESTORAN SEDERHANA ===");
            System.out.println("1. Tambah item menu");
            System.out.println("2. Tampilkan menu");
            System.out.println("3. Terima pesanan");
            System.out.println("4. Simpan menu ke file");
            System.out.println("5. Load menu dari file (replace)");
            System.out.println("6. Keluar");
            System.out.print("Pilih (1-6): ");
            try {
                int pilih = Integer.parseInt(sc.nextLine().trim());
                switch (pilih) {
                    case 1:
                        tambahItemInteractive(menu, sc);
                        break;
                    case 2:
                        menu.tampilkanSemuaMenu();
                        break;
                    case 3:
                        terimaPesanan(menu, sc);
                        break;
                    case 4:
                        try {
                            menu.simpanKeFile(MENU_FILE);
                            System.out.println("Menu tersimpan ke " + MENU_FILE);
                        } catch (IOException e) {
                            System.out.println("Gagal simpan menu: " + e.getMessage());
                        }
                        break;
                    case 5:
                        try {
                            menu.loadDariFile(MENU_FILE);
                            System.out.println("Menu berhasil dimuat ulang dari file.");
                        } catch (IOException e) {
                            System.out.println("Gagal load menu: " + e.getMessage());
                        }
                        break;
                    case 6:
                        running = false;
                        break;
                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka.");
            }
        }

        // sebelum keluar, simpan menu otomatis
        try {
            menu.simpanKeFile(MENU_FILE);
        } catch (IOException e) {
            // ignore
        }
        System.out.println("Keluar. Sampai jumpa!");
    }

    private static void tambahItemInteractive(Menu menu, Scanner sc) {
        System.out.println("Pilih tipe item: 1=Makanan, 2=Minuman, 3=Diskon");
        System.out.print("Tipe: ");
        String tipe = sc.nextLine().trim();
        System.out.print("Nama: ");
        String nama = sc.nextLine().trim();
        double harga = 0.0;
        try {
            System.out.print("Harga (angka): ");
            harga = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Harga tidak valid.");
            return;
        }
        System.out.print("Kategori (contoh: utama, lauk, beverage): ");
        String kategori = sc.nextLine().trim();
        switch (tipe) {
            case "1":
                System.out.print("Jenis Makanan: ");
                String jenisM = sc.nextLine().trim();
                menu.tambahItem(new Makanan(nama, harga, kategori, jenisM));
                System.out.println("Makanan ditambahkan.");
                break;
            case "2":
                System.out.print("Jenis Minuman: ");
                String jenisN = sc.nextLine().trim();
                menu.tambahItem(new Minuman(nama, harga, kategori, jenisN));
                System.out.println("Minuman ditambahkan.");
                break;
            case "3":
                System.out.print("Diskon (contoh 0.10 = 10%): ");
                double d = 0.0;
                try {
                    d = Double.parseDouble(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Diskon tidak valid.");
                    return;
                }
                menu.tambahItem(new Diskon(nama, harga, kategori, d));
                System.out.println("Item diskon ditambahkan.");
                break;
            default:
                System.out.println("Tipe tidak dikenal.");
        }
    }

    private static void terimaPesanan(Menu menu, Scanner sc) {
        if (menu.ukuran() == 0) {
            System.out.println("Menu kosong, tidak bisa menerima pesanan.");
            return;
        }
        Pesanan pesanan = new Pesanan();
        boolean ordering = true;
        while (ordering) {
            menu.tampilkanSemuaMenu();
            System.out.println("Masukkan nomor menu yang ingin dipesan (0 selesai): ");
            try {
                int nomor = Integer.parseInt(sc.nextLine().trim());
                if (nomor == 0) {
                    ordering = false;
                    break;
                }
                try {
                    MenuItem item = menu.cariByIndex(nomor - 1);
                    pesanan.tambahPesanan(item);
                    System.out.println(item.getNama() + " ditambahkan ke pesanan.");
                } catch (IndexOutOfBoundsException ex) {
                    System.out.println("Nomor menu tidak ada.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka.");
            }
        }
        pesanan.tampilkanStruk();
        System.out.print("Simpan struk ke file (y/n)? ");
        String simpan = sc.nextLine().trim().toLowerCase();
        if (simpan.equals("y")) {
            try {
                pesanan.simpanStrukKeFile(STRUK_FILE);
                System.out.println("Struk tersimpan ke " + STRUK_FILE);
            } catch (IOException e) {
                System.out.println("Gagal simpan struk: " + e.getMessage());
            }
        }
    }
}
