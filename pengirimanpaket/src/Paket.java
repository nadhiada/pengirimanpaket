public class Paket {
    private String nomorResi;
    private double berat;
    private String alamatTujuan;
    private String status;

    public Paket(String nomorResi, double berat, String alamatTujuan) {
        this.nomorResi = nomorResi;
        this.berat = berat;
        this.alamatTujuan = alamatTujuan;
        this.status = "PENDING";
    }

    public String getNomorResi() {
        return nomorResi;
    }

    public double getBerat() {
        return berat;
    }

    public String getAlamatTujuan() {
        return alamatTujuan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInfo() {
        return "Resi       : " + nomorResi +
               "\nBerat      : " + berat + " kg" +
               "\nTujuan     : " + alamatTujuan +
               "\nStatus     : " + status;
    }
}
