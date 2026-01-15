public class Main {
    public static void main(String[] args) {
        SistemPengiriman sistem = new SistemPengiriman();

        // Tambah kurir
        Kurir k1 = new Kurir("K001", "Budi", "08123456789");
        Kurir k2 = new Kurir("K002", "Ani"); // overloading constructor
        sistem.tambahKurir(k1);
        sistem.tambahKurir(k2);

        // Tambah paket
        Paket p1 = new Paket("RESI001", 2.5, "Jakarta");
        PaketEkspres p2 = new PaketEkspres("RESI002", 1.2, "Bandung", 1);
        Paket p3 = new Paket("RESI003", 3.0, "Surabaya");
        Paket p4 = new PaketEkspres("RESI004", 0.5, "Yogyakarta", 2);

        sistem.tambahPaket(p1);
        sistem.tambahPaket(p2);
        sistem.tambahPaket(p3);
        sistem.tambahPaket(p4);

        // Tampilkan data awal
        sistem.tampilkanKurir();
        sistem.tampilkanPaket();

        // Tahap 1: proses pengiriman (ambil paket)
        sistem.prosesPengiriman();

        // Tahap 2: selesaikan pengiriman
        sistem.selesaikanPengiriman();

        // Tampilkan data akhir
        System.out.println("=== Data Paket Setelah Pengiriman ===");
        sistem.tampilkanPaket();
    }
}
