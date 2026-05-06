public class elektronik extends produk {
    private int garansiTahun;
    private String merk;
    private static final double PPN = 0.11;

    public elektronik(String nama, String merk, double harga ,int stok, int garansiTahun) {
        super(nama, harga, stok);
        this.merk = merk;
        this.garansiTahun = garansiTahun;
    }

    public String getMerk(){
        return merk;
    }
    public int getGaransiTahun(){
        return garansiTahun;
    }

    @Override
    public void tampilInfo() {
        System.out.println("[ELEKTRONIK]");
        System.out.println("Nama: " + getNama());
        System.out.println("Merek: " + merk);
        System.out.println("Harga: " + getHarga());
        System.out.println("Stok: " + getStok());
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
    
    @Override
    public double hitungPajak(double harga){
        return harga * 0.20;
    }
}
