import java.util.Scanner;

public class Gudang {
    Scanner sc = new Scanner(System.in);
    Barang[] listBarang = new Barang[10];
    int idx;

    public Gudang(){

    }
    public void tambah(Barang b){
        listBarang[idx] = b;
        idx++;
    }

    public void penjualanBarang(){
        System.out.println("Data barang yang ada ");
        for (int i =0; i < idx; i++){
            System.out.println("-----------------------------------------");
            System.out.println("kode  |  Nama    |  Stok   | Harga  ");
            listBarang[i].tampil();
            System.out.println("--------------------------------");
        }

        Barang[] barangDibeli = new Barang[10];
        int [] jumlahDibeli = new int[10];
        int transaksi = 0;

        while (true) {
            System.out.print("Masukkan kode barang yang akan dibeli = ");
            String kode = sc.next();
            System.out.print("Masukkan jumlah barang akan dibeli = ");
            int jumlah = sc.nextInt();
            Barang b =  null;
            for (int i = 0; i < idx; i++) {
                if (listBarang[i].kode.equalsIgnoreCase(kode)) {
                    b = listBarang[i];
                    break;
                }
            }
            if (b != null && b.stok >= jumlah) {
                b.stok -= jumlah;
                b.terjual += jumlah;

                barangDibeli[transaksi] = b;
                jumlahDibeli[transaksi] = jumlah;
                transaksi++;
            } 
            System.out.print("Apakah anda ingin menambahkan Barang yang dibeli? Y / T");
            String tambah = sc.next();
            if (tambah.equalsIgnoreCase("T")) {
                break;
            }
        }
        int total =0;
        System.out.println("-----------------------------------------");
        System.out.println("kode  |  Nama       |  Stok   | Harga  ");
        System.out.println("-----------------------------------------");

        for (int i =0; i < transaksi; i++){
            Barang b = barangDibeli[i];
            int jumlah = jumlahDibeli[i];
            int subtotal = jumlah * b.harga;
            System.out.println(b.kode + "  | " + b.nama + " | " + jumlah + " | " + b.harga + " | " + subtotal);
            total += subtotal;
            System.out.println("------------------------------------");
        }
        System.out.println("-------------------------------------------");
        System.out.println("Total bayar adalah = " + total);

    }
    public void stokTerbanyak(){
        Barang [] sortBarang = new Barang[idx];
        for (int i = 0; i < idx; i++) {
            sortBarang[i] = listBarang[i];
        }
        for (int i = 0; i < sortBarang.length; i++) {
            for (int j = 0; j < sortBarang.length -1 -i; j++) {
                if (sortBarang[j].stok < sortBarang[j+1].stok) {
                    Barang temp = sortBarang[j];
                    sortBarang[j] = sortBarang[j+1];
                    sortBarang[j + 1] = temp;
                }
            }
            
        }
        System.out.println("Berikut ini adalah List Barang dengan stok terbanyak ke sedikit");
        for (int j = 0; j < idx; j++) {
            System.out.println("---------------------------------------");
            System.out.println("-----------------------------------------");
            System.out.println("kode  |  Nama       |  Stok   | Harga  ");
            System.out.println(sortBarang[j].kode + " | " + sortBarang[j].nama + " | " + sortBarang[j].stok + " | " + sortBarang[j].harga);
        }
        System.out.println("------------------------------------------");
    }
    public void barangTerlaris() {
        if (idx == 0) {
            System.out.println("Belum ada data barang.");
            return;
        }
    
        Barang terlaris = listBarang[0];
        for (int i = 1; i < idx; i++) {
            if (listBarang[i].terjual > terlaris.terjual) {
                terlaris = listBarang[i];
            }
        }
    
        System.out.println("Barang terlaris adalah " + terlaris.nama + " dengan jumlah penjualan adalah " + terlaris.terjual);
    }
    public void tampilBarang() {
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < idx; i++) {
            System.out.println("kode | Nama           | Stok | Harga");
            System.out.printf("%s   | %-14s | %4d | %5d%n",
                    listBarang[i].kode,
                    listBarang[i].nama,
                    listBarang[i].stok,
                    listBarang[i].harga);
            System.out.println("--------------------------------------------------");
        }
    }
    
}
