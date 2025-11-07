// Class Menu
class Menu {
    String namaMenu;
    int harga;
    
    // Constructor
    Menu(String namaMenu, int harga) {
        this.namaMenu = namaMenu;
        this.harga = harga;
    }
    
    // Method untuk tampilkan menu
    void tampilMenu() {
        System.out.println(namaMenu + " - Rp " + harga);
    }
}

// Class Pelanggan
class Pelanggan {
    String nama;
    int uangSaku;
    
    // Constructor
    Pelanggan(String nama, int uangSaku) {
        this.nama = nama;
        this.uangSaku = uangSaku;
    }
    
    // Method untuk pesan makanan
    void pesanMakanan(Menu menu) {
        System.out.println("\n--- Pemesanan ---");
        System.out.println("Pelanggan: " + nama);
        System.out.println("Memesan: " + menu.namaMenu);
        System.out.println("Harga: Rp " + menu.harga);
        
        if (uangSaku >= menu.harga) {
            uangSaku = uangSaku - menu.harga;
            System.out.println("Status: BERHASIL");
            System.out.println("Sisa uang: Rp " + uangSaku);
        } else {
            System.out.println("Status: GAGAL");
            System.out.println("Uang tidak cukup!");
        }
    }
}

// Class Warung
class Warung {
    String namaWarung;
    
    // Constructor
    Warung(String namaWarung) {
        this.namaWarung = namaWarung;
    }
    
    // Method untuk sambutan
    void sambutan() {
        System.out.println("================================");
        System.out.println("SELAMAT DATANG DI " + namaWarung);
        System.out.println("================================");
    }
    
    // Method untuk tampilkan daftar menu
    void tampilkanDaftarMenu(Menu menu1, Menu menu2, Menu menu3) {
        System.out.println("\n--- DAFTAR MENU ---");
        menu1.tampilMenu();
        menu2.tampilMenu();
        menu3.tampilMenu();
    }
}

// Class Main
class WarungMakan {
    public static void main(String[] args) {
        // Buat object warung
        Warung warung = new Warung("WARUNG PAK BUDI");
        warung.sambutan();
        
        // Buat object menu
        Menu nasiGoreng = new Menu("Nasi Goreng", 15000);
        Menu mieAyam = new Menu("Mie Ayam", 12000);
        Menu esTeh = new Menu("Es Teh", 5000);
        
        // Tampilkan menu
        warung.tampilkanDaftarMenu(nasiGoreng, mieAyam, esTeh);
        
        // Buat object pelanggan
        Pelanggan andi = new Pelanggan("Andi", 50000);
        Pelanggan budi = new Pelanggan("Budi", 10000);
        
        // Pelanggan pesan makanan
        andi.pesanMakanan(nasiGoreng);
        andi.pesanMakanan(esTeh);
        
        budi.pesanMakanan(mieAyam);
        budi.pesanMakanan(nasiGoreng);
        
        System.out.println("\n================================");
        System.out.println("TERIMA KASIH SUDAH BERKUNJUNG");
        System.out.println("================================");
    }
}