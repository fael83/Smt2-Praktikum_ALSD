import java.util.Scanner;

public class MainFaktorial13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nilai: ");
        int nilai = sc.nextInt();

        Faktorial13 fk = new Faktorial13();
        System.out.println("Nilai faktorial " + nilai +
                            " menggunakan BF: " + fk.faktorialBF(nilai));
        System.out.println("Nilai faktorial " + nilai +
                            " Menggunakan DC: " + fk.faktorialDC(nilai));
    }
}
