import base.produk;

public class main {
    public static void main(String[] args) {
        produk p = new produk("Indomie Goreng",3500,100,"makanan");

        System.out.println(p.stok); // public - boleh
        System.out.println(p.harga); // ERROR - protected, bukan subclass
        System.out.println(p.kategori); // ERROR - default, beda package
        System.out.println(p.nama); // ERROR - private

        p.tampilInfo(); // public method (boleh)
    }
}
