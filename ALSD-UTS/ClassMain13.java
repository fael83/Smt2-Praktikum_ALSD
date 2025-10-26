// 13_Moh. Rafael Abrari
// SIB 1G
import java.util.Scanner;

public class ClassMain13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Barang barang13[] = new Barang[10];
        Gudang gudang13 = new Gudang();

        while (true) {
        System.out.println("1. Input Barang");
        System.out.println("2. Penjualan Barang");
        System.out.println("3. Cek Stok Barang Terbanyak");
        System.out.println("4. Cek Stok Barang Terlaris");
        System.out.println("5. Tampil Barang");
        System.out.print("Pilih menu: ");
        int menu = sc.nextInt();
    
            if (menu == 1) {
                sc.nextLine();
                while (true) {
                    System.out.println("Input data barang");
                    for (int i = 0; i < 3; i++) {
                        System.out.print("Kode = ");
                        String kode = sc.nextLine();
                        System.out.print("Nama = ");
                        String nama = sc.nextLine();
                        // sc.nextLine();
                        System.out.print("stok = ");
                        int stok = sc.nextInt();
                        System.out.print("Harga = ");
                        int harga = sc.nextInt();
                        sc.nextLine();
                        barang13 [i] = new Barang(kode, nama, stok, harga);
                        gudang13.tambah(barang13[i]);
                    }
                    System.out.println("Apakah anda ingin mengulangi? Y /T");
                    String ulang = sc.next();
                    if (ulang.equalsIgnoreCase("T")) {
                        break;
                    }
                }                
            } if (menu == 2) {
                gudang13.penjualanBarang();
            } if (menu == 3) {
                gudang13.stokTerbanyak();
            } if (menu == 4) {
                gudang13.barangTerlaris();
            } if (menu == 5) {
                gudang13.tampilBarang();
            } if (menu == 6) {
             break;
            }
        }
    }
}
