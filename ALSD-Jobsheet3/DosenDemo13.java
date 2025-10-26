import java.util.Scanner;

public class DosenDemo13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String kode, nama, dummy;
        Boolean jenisKelamin;
        int usia;
        Dosen13 [] arrayOfDosen = new Dosen13[3];
        for (int i = 0; i < arrayOfDosen.length; i++) {
            System.out.println("Masukkan Data Dosen ke-" + (i+1));
            System.out.print("Kode            : ");
            kode = sc.nextLine();
            System.out.print("Nama            : ");
            nama = sc.nextLine();
            while (true) {
                System.out.print("Jenis Kelamin   : ");
                dummy = sc.nextLine();
                if (dummy.equalsIgnoreCase("pria")) {
                    jenisKelamin = true;
                    break;
                } else if (dummy.equalsIgnoreCase("wanita")) {
                    jenisKelamin = false;
                    break;
                } else {
                    System.out.println("Input tidak valid! Masukkan (Pria/Wanita)");
                }
            }
            System.out.print("Usia            : ");
            dummy = sc.nextLine();
            usia = Integer.parseInt(dummy);
            System.out.println("-------------------------");

            arrayOfDosen[i] = new Dosen13(kode, nama, jenisKelamin, usia);
        }
        int i = 0;
        for (Dosen13 dsn : arrayOfDosen) {
            System.out.println("Data Dosen ke-" + (i+1));
            System.out.println("Kode            : " + dsn.kode);
            System.out.println("Nama            : " + dsn.nama);
            System.out.println("Jenis Kelamin   : " + (dsn.jenisKelamin ? "Pria" : "Wanita"));
            System.out.println("Usia            : " + dsn.usia);
            System.out.println("-----------------------");
            i++;
        }
        DataDosen13 dataDosen = new DataDosen13();
        dataDosen.dataSemuaDosen(arrayOfDosen);
        dataDosen.jumlahDosenPerJenisKelamin(arrayOfDosen);
        dataDosen.rerataUsiaDosenPerJenisKelamin(arrayOfDosen);
        dataDosen.infoDosenPalingTua(arrayOfDosen);
        dataDosen.infoDosenPalingMuda(arrayOfDosen);
    }
}
