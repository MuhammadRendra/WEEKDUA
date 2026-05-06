public class makanan extends produk {
    private String expired;
    private String kategori;

    public makanan(String nama, double harga, int stok, String expired) {
        super(nama, harga, stok);
        this.expired = expired;
        this.kategori = kategori;
    }

    public String getExpired() {
        return expired;
    }

    public String getKategori() {
        return kategori;
    }

    @Override
    public void tampilInfo() {
        System.out.println("[MAKANAN]");
        System.out.println("Kategori: " + kategori);
        System.out.println("Expired: " + expired);
        System.out.println("__________");
    }

    public double hitungDiskon(int jumlahBeli) {
        if (jumlahBeli >= 10) {
            return hitungTotalHarga(jumlahBeli) * 0.05;
            return 0;
        }
    }

    public double hitungDiskon(int jumlahBeli, double persenDiskon){
        return hitungTotalHarga(jumlahBeli) * (persenDiskon / 100);
    }

    public double hitungHargaSetelahDiskon(int jumlahBeli){
        return hitungTotalHarga(jumlahBeli) - hitungDiskon(jumlahBeli);
    }
    public void setExpired(int expired) {
        if (expired < 0) {
            System.out.println("Masa Expiried Tidak Boleh Negatif");
        } else {
            this.expired = expired;
        }
    }
}
