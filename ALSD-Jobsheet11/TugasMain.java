import java.util.Scanner;

public class TugasMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SLLTugas sll = new SLLTugas(4);
        MahasiswaTugas []mhs = new MahasiswaTugas[100];
        int i =0;
        int menu;

        do {
            System.out.println("\n=== Menu Layanan Unit Kemahasiswaan ===");
            System.out.println("1. Mendaftarkan Mahasiswa ");
            System.out.println("2. Cek Antrian Kosong");
            System.out.println("3. Cek Antrian Penuh");
            System.out.println("4. Kosongkan Antrian");
            System.out.println("5. Menambahkan Antrian");
            System.out.println("6. Panggil Antrian");
            System.out.println("7. Tampilkan Antrian Terdepan dan Paling Akhir");
            System.out.println("8. Tampilkan Jumlah Mahasiswa yang Mengantri");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();sc.nextLine();
            switch (menu) {
                case 1:
                    System.out.println("Masukkan Data Mahasiswa");
                    System.out.print("NIM: ");
                    String nim = sc.nextLine();
                    System.out.print("Nama: ");
                    String nama = sc.nextLine();
                    System.out.print("Kelas: ");
                    String kelas = sc.nextLine();
                    System.out.print("IPK: ");
                    double ipk = sc.nextDouble();
                    sc.nextLine();
                    mhs[i++] = new MahasiswaTugas(nim, nama, kelas, ipk);
                    break;
                case 2:
                    System.out.println(sll.isEmpty() ? "Antrian kosong" : "Antrian tidak kosong");
                    break;
                case 3:
                    System.out.println(sll.isFull() ? "Antrian penuh" : "Antrian belum penuh");
                    break;
                case 4:
                    sll.kosongkanAntrian();
                    break;
                case 5:
                    if (i == 0) {
                        System.out.println("Belum ada mahasiswa yang didaftarkan. Silakan daftar terlebih dahulu (menu 1).");
                        break;
                    }
                    System.out.print("Masukkan nama mahasiswa yang ditambahkan ke antrian: ");
                    String key = sc.nextLine();
                    boolean ditemukan = false;
                    for (int j = 0; j < mhs.length; j++) {
                        if (mhs[j].nama.equalsIgnoreCase(key)) {
                            sll.tambahkanAntrian(mhs[j]);
                            System.out.println("Mahasiswa dengan nama " + mhs[j].nama + " berhasil ditambahkan ke antrian");
                            ditemukan = true;
                            break;
                        }
                    }
                    if (!ditemukan) {
                        System.out.println("Mahasiswa dengan nama " + key + " tidak ditemukan.");
                    }
                    break;
                case 6:
                    sll.MemanggilAntrian();
                    break;
                case 7:
                    sll.tampilkanAntrianDepanDanAkhir();
                    break;
                case 8:
                    sll.tampilkanJumlahAntrian();
                    break;
                case 0:
                    System.out.println("Terima Kasih!");
                    break;
                default:
                    System.out.println("Menu tidak tersedia");
                    break;
            }
        } while (menu != 0);
    }    
}