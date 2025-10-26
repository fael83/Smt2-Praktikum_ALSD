import java.util.Scanner;
public class Pemilihan {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nilai [] = new int[4];
        float hasilAkhir= 0;
        String nilaiHuruf = " ";
        System.out.println("Program Menghitung Nilai Akhir");
        System.out.println("=========================");
        System.out.print("Masukkan Nilai Tugas: ");
        nilai[0] = sc.nextInt();
        System.out.print("Masukkan Nilai Kuis: ");
        nilai[1] = sc.nextInt();
        System.out.print("Masukkan Nilai UTS: ");
        nilai[2] = sc.nextInt();
        System.out.print("Masukkan Nilai UAS: ");
        nilai[3] = sc.nextInt();
        System.out.println("=========================");
        System.out.println("=========================");
        for (int i = 0; i < nilai.length; i++){
            if (nilai[i] <= 0 || nilai[i] >=100) {
                System.err.println("Nilai tidak valid");
                System.out.println("=========================");
                System.out.println("=========================");
                return;
            } else
                    if (i == 0) { 
                        hasilAkhir += nilai[i] * 0.20;
                    } if (i==1) {
                        hasilAkhir += nilai[i] * 0.20;
                    } if (i==2) {
                        hasilAkhir += nilai[i] * 0.30;
                    } if (i==3) {
                        hasilAkhir += nilai[i] * 0.40;
                    }
            }  for (int a=0;a<=7;a++){
                    if (hasilAkhir > 80 && hasilAkhir <=100) {
                        nilaiHuruf = "A";
                    } if (hasilAkhir > 73 && hasilAkhir <=80) {
                        nilaiHuruf = "B+";
                    } if (hasilAkhir > 65 && hasilAkhir <=73) {
                        nilaiHuruf = "B";
                    } if (hasilAkhir > 60 && hasilAkhir <=65) {
                        nilaiHuruf = "C+";
                    } if (hasilAkhir > 50 && hasilAkhir <=60) {
                        nilaiHuruf = "C";
                    } if (hasilAkhir > 39 && hasilAkhir <=50) {
                        nilaiHuruf = "D";
                    } if (hasilAkhir <= 39) {
                        nilaiHuruf = "E";
                    } 
        }
        System.out.println("Nilai Akhir : " + hasilAkhir);
        System.out.println("Nilai Huruf : " + nilaiHuruf);
        System.out.println("=========================");
        System.out.println("=========================");
        String D = "D", E = "E";
        if (nilaiHuruf == D || nilaiHuruf == E) {
            System.out.println("ANDA TIDAK LULUS");
        } else 
            System.out.println("SELAMAT ANDA LULUS");
    }
}