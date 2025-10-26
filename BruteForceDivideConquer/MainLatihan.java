import java.util.Scanner;

public class MainLatihan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
    String [][] namaNimTahun = {
        {"Ahmad", "220101001", "2022"},
        {"Budi", "220101002", "2022"},
        {"Cindy", "220101003", "2021"},
        {"Dian", "220101004", "2021"},
        {"Eko", "220101005", "2023"},
        {"Fajar", "220101006", "2020"},
        {"Gina", "220101007", "2023"},
        {"Hadi", "220101008", "2020"}
    };
    int [] nilaiUTS = {78, 85, 90, 76, 92, 88, 80, 82};
    int [] nilaiUAS = {82, 88, 87, 79, 95, 85, 83, 84};

    int n = nilaiUTS.length;
    int nilaiMax = LatihanPraktiku.nilaiUtsTinggiDC(nilaiUTS, 0, n - 1);
    System.out.println("Nilai Tertinggi UTS adalah: " + nilaiMax); 

    int x = nilaiUAS.length;
    int nilaiMin = LatihanPraktiku.nilaiUasRendahDC(nilaiUAS, 0, x - 1);
    System.out.println("Nilai Terendah UAS adalah: " + nilaiMin);

    double rataRata = (float) LatihanPraktiku.rataRataUas(nilaiUAS);
    System.out.println("Rata-Rata nilai UAS adalah: " + rataRata);
    }
}
