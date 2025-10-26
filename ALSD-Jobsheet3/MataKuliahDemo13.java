import java.util.Scanner;
public class MataKuliahDemo13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Masukkan Jumlah Data mata Kuliah : ");
        int jmlData = sc.nextInt();
        MataKuliah13[]arrayOfMataKuliah = new MataKuliah13[jmlData];
        String kode, nama, dummy;
        int sks, jumlahJam;

        for (int i = 0; i < arrayOfMataKuliah.length; i++) {
            System.out.println("Masukkan Data Mata Kuliah ke-" +(i+1));
            arrayOfMataKuliah[i] = new MataKuliah13();
            arrayOfMataKuliah[i].tambahData();

        }
        for (int i = 0; i < arrayOfMataKuliah.length; i++) {
            System.out.println("Data Mata Kuliah ke-" +(i+1));
            arrayOfMataKuliah[i].cetakInfo();
        }
    }    
}
