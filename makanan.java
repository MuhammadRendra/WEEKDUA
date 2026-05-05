public class makanan extends produk {
    private int expired;
    public makanan(String nama, double harga, int stok, String kategori, int expired){
        super(nama, harga, stok, kategori);
        this.expired = expired;
    }

@Override
    public void tampilInfo(){
        System.out.println("Makanan");
        super.tampilInfo();
        System.out.println("Masa Expired: " + expired + "Hari");
    }

    public void setExpired(int expired){
        if (expired<0) {
            System.out.println("Masa Expiried Tidak Boleh Negatif");
        }else{
            this.expired = expired;
        }
    }
}
