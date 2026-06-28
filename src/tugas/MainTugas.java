package tugas;

// Nama: Syahru Rahmadani
// NPM: 2410010259

public class MainTugas {
    public static void main(String[] args) {
        String[] kategori = {"Oli", "Ban", "Aksesoris", "Kampas Rem"};
        System.out.println("== Kategori Barang ==");
        for (String k : kategori) {
            System.out.println("- " + k);
        }

        Gudang gudang = new Gudang("barang.txt");
        gudang.tambahBarang(new Barang("Oli Motul 5100", 150000, 10));
        gudang.tambahBarang(new Barang("Ban Michelin Pilot", 450000, 5));
        gudang.tambahBarang(new Barang("Kampas Rem Daytona", 60000, 20));
        gudang.tambahBarang(new Barang("Busi NGK Iridium", 120000, 15));
        gudang.tambahBarang(new Barang("Rantai SSS", 250000, 8));

        gudang.tampilkanSemua();
        gudang.totalNilai();
        gudang.simpanKeBerkas();

        System.out.println("\n-- Memuat Objek Gudang Baru --");
        
        Gudang gudangBaru = new Gudang("barang.txt");
        gudangBaru.muatDariBerkas();
        gudangBaru.tampilkanSemua();
        gudangBaru.totalNilai();
    }
}