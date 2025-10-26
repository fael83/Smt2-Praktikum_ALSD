import java.util.Scanner;
public class Function {
    static int stockBunga [][] = {
        {10, 5, 15, 7},
        {6, 11, 9, 12},
        {2, 10, 10, 5},
        {5, 7, 12, 9}
    };
    static double [] harga = {75000.0, 50000.0, 60000.0, 10000.0};
    static void pendapatan(){
        double [] hasilAkhir = new double[4];
        for (int i = 0; i < stockBunga[0].length; i++){
            double hasil = 0;
            for (int j = 0; j < stockBunga.length;j++){
                hasil += harga[j] * stockBunga[i][j];
            }
            hasilAkhir[i] += (double) hasil;
        }
        for (int i = 0; i < stockBunga[0].length; i++){
            System.out.println("Royal Garden " + (i + 1) + " Mendapatkan Penghasilan Rp " + hasilAkhir[i]);
        }
    }
    static void penguranganStock(){
        int bungaMati[] = {-1, -2, 0, -5};
        String jenisBunga [] = {"Aglonema", "Keladi", "Alocasia", "Mawar"};
        System.out.println("==================================================");
        System.out.println("Informasi tambahan!" +
                            "\npengurangan stock pada RoyalGarden 4 karena terdapat bunga yang mati."+
                            "\nDengan rincian: Aglonema mati 1, Keladi mati 2, Alocasia 0, Mawar mati 5.");
                            System.out.println("===========================");
        System.out.println("Jumlah stock sebelum pengurangan :");
        for (int i = 0; i < stockBunga[3].length; i++){
            System.out.println(jenisBunga[i] + " " + stockBunga[3][i] + " Bunga");
        } 
        System.out.println("===========================");
        System.out.println("Jumlah stock setelah pengurangan :");
        for (int i = 0; i < stockBunga[3].length; i++){
            System.out.println(jenisBunga[i] + " " + (stockBunga[3][i] += bungaMati[i]) + " Bunga");
        } 
    }
    public static void main(String[] args) {
        pendapatan();
        penguranganStock();
    }
}