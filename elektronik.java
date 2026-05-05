public class elektronik extends produk {
    private int garansi;

    public elektronik(String nama, double harga, int stok, String kategori, int garansi) {
        super(nama, harga, stok, kategori);
        this.garansi = garansi;
    }

    @Override
    public void tampilInfo() {
        System.out.println("Elektornik");
        super.tampilInfo();
        System.out.println("Masa garansi: " + garansi + "Hari");
    }

    public void setgaransi(int garansi) {
        if (garansi < 0) {
            System.out.println("Masa Berlaku Harus Lebih Dari 0 Hari");
        } else {
            this.garansi = garansi;
        }
    }
}
