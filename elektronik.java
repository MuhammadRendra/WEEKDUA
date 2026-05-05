public class elektronik extends produk {
    private int garansi;
    public elektronik(String nama, double harga, int stok, String kategori, int garansi){
        super(nama, harga, stok, kategori);
        this.garansi = garansi;
    }


    public void tampilkanData(){
        super.tampilInfo();
        System.out.println("Masa garansi: " + garansi + "Hari");
    }

    public void setgaransi(int garansi){
        if (garansi < 0) {
            this.garansi = garansi;
        }else{
            System.out.println("Tidak boleh negatif");
        }
    }
}


