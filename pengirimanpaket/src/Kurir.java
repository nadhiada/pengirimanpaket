public class Kurir {
    private String idKurir;
    private String nama;
    private String noHp;

    public Kurir(String idKurir, String nama, String noHp) {
        this.idKurir = idKurir;
        this.nama = nama;
        this.noHp = noHp;
    }

    public Kurir(String idKurir, String nama) {
        this(idKurir, nama, "Belum ada nomor HP");
    }

    public String getInfo() {
        return "ID Kurir   : " + idKurir + "\n" +
               "Nama       : " + nama + "\n" +
               "No HP      : " + noHp;
    }

    // versi 1: otomatis cek apakah paket ekspres
    public void antarPaket(Paket p) {
        boolean prioritas = (p instanceof PaketEkspres); 
        antarPaket(p, prioritas); // panggil versi ke-2
    }

    // versi 2: overloading, dipanggil internal
    public void antarPaket(Paket p, boolean prioritas) {
        System.out.println("Kurir " + nama + " mengambil paket" +
                           (prioritas ? " (Prioritas)" : "") + ":");
        System.out.println(p.getInfo());
        p.setStatus("IN_TRANSIT");
        System.out.println("--> Status sekarang: IN_TRANSIT\n");
    }

    public void selesaikanPengiriman(Paket p) {
        System.out.println("Kurir " + nama + " menyelesaikan pengiriman paket:");
        System.out.println(p.getInfo());
        p.setStatus("DELIVERED");
        System.out.println("--> Paket selesai dikirim (Status: DELIVERED)\n");
    }
}