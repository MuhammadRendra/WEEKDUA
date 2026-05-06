public class elektronik extends produk {
    private int garansiTahun;
    private String merk;
    private static final double PPN = 0.11;

    public elektronik(String nama, double harga, int stok, String kategori, int garansiTahun) {
        super(nama, harga, stok, kategori);
        this.garansiTahun = garansiTahun;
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
