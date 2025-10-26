import java.util.Scanner;
public class TugasMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianTugas antrian = new AntrianTugas(10);
        int pilihan;

        do {
            System.out.println("\n=== Menu Antrian Layanan KRS ===");
            System.out.println("1. Tambah Mahasiswa ke Antrian");
            System.out.println("2. Proses KRS Mahasiswa (minimal 2 mahasiswa)");
            System.out.println("3. Lihat Semua Antrian");
            System.out.println("4. Lihat 2 Antrian Paling Terdepan");
            System.out.println("5. Lihat Antrian Paling Akhir");
            System.out.println("6. Cetak Jumlah Antrian");
            System.out.println("7. Cetak Jumkah yang Selesai Proses KRS");
            System.out.println("8. Cetak Jumlah yang Belum Selesai Proses KRS");
            System.out.println("9. Kosongkan Semua Antrian");
            System.out.println("0. Keluar");
            System.out.println("----------------");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt(); sc.nextLine();
            switch (pilihan) {
                case 1:
                    System.out.print("NIM   : ");
                    String nim = sc.nextLine();
                    System.out.print("Nama  : ");
                    String nama = sc.nextLine();
                    System.out.print("Prodi   : ");
                    String prodi = sc.nextLine();
                    System.out.print("Kelas   : ");
                    String kelas = sc.nextLine();
                    KRSMahasiswa mhs = new KRSMahasiswa(nim, nama, prodi, kelas);
                    antrian.tambahAntrian(mhs);
                    break;
                case 2:
                    antrian.layaniProsesKRS();
                    break;
                case 3:
                    antrian.tampilkanSemua();
                    break;
                case 4:
                    antrian.tampilkan2AntrianTerdepan();
                    break;
                case 5:
                    antrian.tampilkanAntrianPalingAkhir();
                    break;
                case 6:
                    System.out.println("Jumlah antrian yang belum diproses : " + antrian.getJumahAntrian());
                    break;
                case 7:
                    System.out.println("Jumlah Mahasiswa yang selesai proses KRS : " + antrian.selesaiProsesKRS());
                    break;
                case 8:
                    System.out.println("Jumlah Mahasiswa yang belum proses KRS : " + antrian.belumProsesKRS());
                    break;
                case 9:
                    antrian.clear();
                case 0:
                    System.out.println("Terima kasih.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);
        sc.close();
    }
}

