import java.util.Scanner;

public class DLLMain {
    public static void main(String[] args){
        DoubleLinkList list = new DoubleLinkList();
        Scanner scan = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\nMenu Double Link List Mahasiswa");
            System.out.println("1. Tambah di awal");
            System.out.println("2. Tambah di akhir");
            System.out.println("3. Hapus dari awal");
            System.out.println("4. Hapus dari akhir");
            System.out.println("5. Tampilkan data");
            System.out.println("6. Cari Mahasiswa berdasarkan NIM");
            System.out.println("7. Tambah setelah NIM mahasiswa lain");
            System.out.println("8. Tambahkan mahasiswa ke indeks tertentu");
            System.out.println("9. Hapus setelah nim tertentu");
            System.out.println("10. Hapus indeks tertentu");
            System.out.println("11. Tampilkan data pada indeks pertama");
            System.out.println("12. Tampilkan data pada indeks terakhir");
            System.out.println("13. Tampilkan data pada indeks tertentu");
            System.out.println("14. Tampilkan jumlah data");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scan.nextInt();
            scan.nextLine();
            

            switch (pilihan) {
                case 1 -> {
                    Mahasiswa01 mhs = inputMahasiswa(scan);
                    list.addFirst(mhs);
                }
                case 2 -> {
                    Mahasiswa01 mhs = inputMahasiswa(scan);
                    list.addLast(mhs);
                }
                case 3 -> list.removeFirst();
                case 4 -> list.removeLast();
                case 5 -> list.print();
                case 6 -> {
                    System.out.print("Masukkan NIM yang dicari: ");
                    String nim = scan.nextLine();
                    Mahasiswa01 found = list.search(nim);
                    if (found != null) {
                        System.out.println("Data ditemukan");
                        found.tampil();
                    } else {
                        System.out.println("Data tidak ditemukan");
                    }
                }
                case 7 -> {
                    Mahasiswa01 mhs = inputMahasiswa(scan);
                    System.out.print("Masukkan NIM mahasiswa (data akan disisipkan setelah nim ini): ");
                    String keyNim = scan.nextLine();
                    list.insertAfter(keyNim, mhs);
                }
                case 8 ->{
                    Mahasiswa01 mhs = inputMahasiswa(scan);
                    System.out.print("Masukkan ke indeks ke berapa: ");
                    int index = scan.nextInt();
                    list.add(index, mhs);
                }
                case 9 -> {
                    System.out.print("Masukkan NIM (data akan dihapus setelah nim ini):");
                    String key = scan.nextLine();
                    list.removeAfter(key);
                }
                case 10 -> {
                    System.out.print("Masukkan indeks ke berapa: ");
                    int index = scan.nextInt();
                    list.remove(index);
                }
                case 11 -> list.getFirst();
                case 12 -> list.getLast();
                case 13 -> {
                    System.out.print("MAsukkan indeks ke berapa: ");
                    int index = scan.nextInt();
                    list.getIndex(index);
                }
                case 14 -> list.printSize();
                case 0 -> System.out.println("Keluar dari program");
                default -> System.out.println("Pilihan tidak valid");
            }
        } while (pilihan != 0);   
        scan.close();     
    }    
    public static Mahasiswa01 inputMahasiswa(Scanner scan) {
    System.out.print("Masukkan NIM: ");
    String nim = scan.nextLine();
    System.out.print("Masukkan Nama: ");
    String nama = scan.nextLine();
    System.out.print("Masukkan Prodi: ");
    String prodi = scan.nextLine();
    System.out.print("Masukkan ipk: ");
    double ipk = scan.nextDouble();
    scan.nextLine();

    return new Mahasiswa01(nim, nama, prodi, ipk);
    }

}