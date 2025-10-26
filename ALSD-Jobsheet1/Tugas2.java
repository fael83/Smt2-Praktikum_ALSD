import java.util.Scanner;
public class Tugas2 {
 
    public static void tampilkanMenu() {
        System.out.println("===== KALKULATOR KUBUS =====");
        System.out.println("1. Hitung Volume Kubus");
        System.out.println("2. Hitung Luas Permukaan Kubus");
        System.out.println("3. Hitung Keliling Kubus");
        System.out.println("4. Keluar");
        System.out.print("Pilih menu: ");
    } 
    public static double hitungVolume(double sisi) {
        return sisi * sisi * sisi;   
    } 
    public static double hitungLuasPermukaan(double sisi) {
        return 6 * (sisi * sisi);   
    } 
    public static double hitungKeliling(double sisi) {
        return 12 * sisi;  
    } 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;
        double sisi;
        
        do {
            tampilkanMenu();
            pilihan = scanner.nextInt();

            if (pilihan < 1 || pilihan > 4) {
                System.out.println("Pilihan tidak valid! Silakan coba lagi.");
                System.out.println();
                continue;
            }
            
            if (pilihan == 4) {
                System.out.println("Terima kasih");
                break;
            }

            System.out.print("Masukkan panjang sisi kubus: ");
            sisi = scanner.nextDouble();
            
            switch (pilihan) {
                case 1:
                    System.out.println("Volume Kubus: " + hitungVolume(sisi));
                    System.out.println();
                    break;
                case 2:
                    System.out.println("Luas Permukaan Kubus: " + hitungLuasPermukaan(sisi));
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Keliling Kubus: " + hitungKeliling(sisi));
                    System.out.println();
                    break;
            } 
            
        } while (true);
    }
} 
