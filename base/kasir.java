package base;

public class kasir {
    void cekProduk(produk p){
        System.out.println(p.stok); // karena di  produk java itu public, boleh
        System.out.println(p.harga); // karena di produk java itu protected - boleh, dalam 1 package
        System.out.println(p.kategori); // karena di produk java itu default - boleh, dlm 1 package
        System.out.println(p.nama); // karena di produk java itu private
    }
}
