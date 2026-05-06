public class elektronik extends produk {
    private int garansiTahun;
    private String merek;
    private static final double PPN = 0.11;

    public elektronik(String nama, String merk, double harga ,int stok, int garansiTahun) {
        super(nama, harga, stok);
        this.merek = merek;
        this.garansiTahun = garansiTahun;
    }

    public String getMerek(){
        return merek;
    }
    public int getGaransiTahun(){
        return garansiTahun;
    }

    @Override
    public void tampilInfo() {
        System.out.println("[ELEKTRONIK]");
        System.out.println("Nama: " + getNama());
        System.out.println("Merek: " + getMerek());
        System.out.println("Masa garansi: " + garansiTahun + " Tahun");
        System.out.println("__________");
    }

    public double hitungDiskon(int jumlahBeli){
        return hitungTotalHarga(jumlahBeli) * PPN;
    }
    public double hitungDiskon(int jumlahBeli, double persenPajak){
        return hitungTotalHarga(jumlahBeli) * (persenPajak / 100);
    }

    public double hitungHargaSetelahPajak(int jumlahBeli){
        return hitungTotalHarga(jumlahBeli) + hitungPajak(jumlahBeli);
    }
    public void setgaransi(int garansiTahun) {
        if (garansiTahun < 0) {
            System.out.println("Masa Berlaku Harus Lebih Dari 0 Hari");
        } else {
            this.garansiTahun = garansiTahun;
        }
    }
}
