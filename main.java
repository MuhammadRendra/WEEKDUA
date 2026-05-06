public class main {
    public static void main(String[] args) {
        elektronik laptop = new elektronik("laptop Asus",   "Asus",8500000, 10, 2);
        elektronik hp = new elektronik("HP Samsung",   "Samsung",3200000, 25, 1);
        makanan indomie = new makanan("Indomie Goreng",   3500, 100, "2026-12-01", "Mie Instan");
        makanan roti = new makanan("Roti Tawar",   8000, 50, "2026-04-30", "Roti");
       
        System.out.println("====DAFTAR PRODUK====");
        laptop.tampilInfo();
        hp.tampilInfo();
        indomie.tampilInfo();
        roti.tampilInfo();
    }
}
