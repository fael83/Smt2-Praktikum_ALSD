import java.util.Scanner;
public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nilaiAngka [] = new int[9];
        String MK[] = new String[9];
        String nilaiHuruf[] = new String[9];
        double [] bobotNilai = new double[9];
        System.out.println("=========================");
        System.out.println("Program Menghitung IP Semester");
        System.out.println("=========================");
        for (int i = 0; i < MK.length; i++){
            System.out.print("Masukkan Nama MK ke-" + (i + 1) + ": ");
            MK[i] = sc.nextLine();
            System.out.print("Masukkan Nilai Angka untuk MK " + MK[i] + ": ");
            nilaiAngka[i] = sc.nextInt();
            sc.nextLine();
            
            if (nilaiAngka[i] <= 0 || nilaiAngka[i] >=100) {
                System.err.println("Nilai tidak valid");
                System.out.println("=========================");
                System.out.println("=========================");
                return;
            }

            if (nilaiAngka[i] > 80 && nilaiAngka[i] <=100) {
                nilaiHuruf[i] = "A";
                bobotNilai[i] = 4.0;
            } if (nilaiAngka[i] > 73 && nilaiAngka[i] <=80) {
                nilaiHuruf[i] = "B+";
                bobotNilai[i] = 3.5;
            } if (nilaiAngka[i] > 65 && nilaiAngka[i] <=73) {
                nilaiHuruf[i] = "B";
                bobotNilai[i] = 3.0;
            } if (nilaiAngka[i] > 60 && nilaiAngka[i] <=65) {
                nilaiHuruf[i] = "C+";
                bobotNilai[i] = 2.5;
            } if (nilaiAngka[i] > 50 && nilaiAngka[i] <=60) {
                nilaiHuruf[i] = "C";
                bobotNilai[i] = 2.0;
            } if (nilaiAngka[i] > 39 && nilaiAngka[i] <=50) {
                nilaiHuruf[i] = "D";
                bobotNilai[i] = 1.0;
            } if (nilaiAngka[i] <= 39) {
                nilaiHuruf[i] = "E";
                bobotNilai[i] = 0.0;
            }
        }
        System.out.println("====================");
        System.out.println("Hasil Konversi Nilai");
        System.out.println("====================");
        System.out.println("MK                         Nilai Angka     Nilai Huruf       Bobot Nilai");
        for (int j = 0; j < nilaiAngka.length; j++){
            System.out.println(MK[j] + "\t\t\t\t" + nilaiAngka[j] + "\t\t" + nilaiHuruf[j] + "\t\t" + bobotNilai[j]);                  
        }
        double totalBobot = 0;
        for (int i = 0; i < nilaiAngka.length; i++){
            totalBobot += bobotNilai[i];
        }
        System.out.println("====================");
        double ipk = (double) totalBobot / nilaiAngka.length;
        System.out.println("IP :  " + ipk);
    }
}
