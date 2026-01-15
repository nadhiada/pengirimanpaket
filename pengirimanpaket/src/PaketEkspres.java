public class PaketEkspres extends Paket {
    private int estimasiHari;

    public PaketEkspres(String nomorResi, double berat, String alamatTujuan, int estimasiHari) {
        super(nomorResi, berat, alamatTujuan);
        this.estimasiHari = estimasiHari;
    }

    public int getEstimasiHari() {
        return estimasiHari;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
               "\nPrioritas  : Ya" +
               "\nEstimasi   : " + estimasiHari + " hari (Ekspres)";
    }
}