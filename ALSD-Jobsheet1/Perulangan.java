import java.util.Scanner;
public class Perulangan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan Nim :");
        String NIM = sc.next();
        System.out.println("=======================");
        // long n = NIM % 100;
        String duaDigit = NIM.substring(9,12);
        int n = Integer.parseInt(duaDigit);
        System.out.println("n : " + n);
        for(int i=1;i<=n;i++){
            if (i %2 !=0 ) {
                System.out.print("*");
            } else if (i==6 || i==10){
                continue;
            } else 
                System.out.print(i);
        }
    }
}