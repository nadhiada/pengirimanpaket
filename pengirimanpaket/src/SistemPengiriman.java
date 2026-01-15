import java.util.ArrayList;
import java.util.List;

public class SistemPengiriman {
    private List<Paket> daftarPaket;
    private List<Kurir> daftarKurir;

    public SistemPengiriman() {
        daftarPaket = new ArrayList<>();
        daftarKurir = new ArrayList<>();
    }

    public void tambahPaket(Paket p) {
        daftarPaket.add(p);
    }

    public void tambahKurir(Kurir k) {
        daftarKurir.add(k);
    }

    public void tampilkanKurir() {
        System.out.println("=== Data Kurir ===");
        for (Kurir k : daftarKurir) {
            System.out.println(k.getInfo() + "\n");
        }
    }

    public void tampilkanPaket() {
        System.out.println("=== Data Paket ===");
        for (Paket p : daftarPaket) {
            System.out.println(p.getInfo() + "\n");
        }
    }

    // tahap 1: proses pengiriman (ambil paket)
    public void prosesPengiriman() {
        if (daftarKurir.isEmpty()) {
            System.out.println("Tidak ada kurir tersedia!");
            return;
        }
        System.out.println("=== Proses Pengiriman ===");
        for (int i = 0; i < daftarPaket.size(); i++) {
            Kurir kurir = daftarKurir.get(i % daftarKurir.size());
            Paket paket = daftarPaket.get(i);

            kurir.antarPaket(paket); // cukup panggil versi 1
        }
    }

    // tahap 2: selesaikan pengiriman
    public void selesaikanPengiriman() {
        if (daftarKurir.isEmpty()) {
            System.out.println("Tidak ada kurir tersedia!");
            return;
        }
        System.out.println("=== Penyelesaian Pengiriman ===");
        int i = 0;
        for (Paket p : daftarPaket) {
            Kurir kurir = daftarKurir.get(i % daftarKurir.size());
            if (!p.getStatus().equals("DELIVERED")) { // biar gak dikirim 2x
                kurir.selesaikanPengiriman(p);
            }
            i++;
        }
    }
}
