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

    public void tampilkanData() {
        super.tampilInfo();
        System.out.println("Masa garansi: " + garansiTahun + "Hari");
    }

    public void setgaransi(int garansiTahun) {
        if (garansiTahun < 0) {
            System.out.println("Masa Berlaku Harus Lebih Dari 0 Hari");
        } else {
            this.garansiTahun = garansiTahun;
        }
    }
}
