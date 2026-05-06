public class makanan extends produk {
    private String expired;
    private String kategori;
    
    public makanan(String nama, double harga, int stok, String expired){
        super(nama, harga, stok);
        this.expired = expired;
        this.kategori = kategori;
    }

    public String getExpired(){
        return expired;
    }

    public String getKategori(){
        return kategori;
    }
    public void tampilkanData(){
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
