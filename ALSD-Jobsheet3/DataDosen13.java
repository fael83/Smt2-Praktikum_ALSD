public class DataDosen13 {
    public static void dataSemuaDosen(Dosen13[] arrayOfDosen) {
        System.out.println("---Data Semua Dosen---");
        for (Dosen13 dsn : arrayOfDosen) {
            System.out.println("Kode            : " + dsn.kode);
            System.out.println("Nama            : " + dsn.nama);
            System.out.println("Jenis Kelamin   : " + dsn.jenisKelamin);
            System.out.println("Usia            : " + dsn.usia);
            System.out.println("-----------------------");
        }  
    }
    public static void jumlahDosenPerJenisKelamin(Dosen13[] arrayOfDosen) {
        int pria = 0, wanita = 0;
        for (Dosen13 dsn : arrayOfDosen) {
            if (dsn.jenisKelamin==true) {
                pria++;
            } else if (dsn.jenisKelamin==false) {
                wanita++;
            }
        }
        System.out.println("Jumlah Dosen Pria   : " + pria);
        System.out.println("Jumlah Dosen Wanita : " + wanita);
  }
    public void rerataUsiaDosenPerJenisKelamin(Dosen13[] arrayOfDosen) {
        int totalUsiaPria = 0, totalUsiaWanita = 0, countPria = 0, countWanita = 0;
        for (Dosen13 dosen : arrayOfDosen) {
            if (dosen.jenisKelamin) {
                totalUsiaPria += dosen.usia;
                countPria++;
            } else {
                totalUsiaWanita += dosen.usia;
                countWanita++;
            }
        }
        System.out.println("Rata-rata usia Dosen Pria : " + (countPria == 0 ? 0 : (double) totalUsiaPria / countPria));
        System.out.println("Rata-rata usia Dosen Wanita : " + (countWanita == 0 ? 0 : (double) totalUsiaWanita / countWanita));
    }
    public void infoDosenPalingTua(Dosen13[] arrayOfDosen) {
        if (arrayOfDosen.length == 0) return;
        Dosen13 palingTua = arrayOfDosen[0];
        for (Dosen13 dosen : arrayOfDosen) {
            if (dosen.usia > palingTua.usia) {
                palingTua= dosen;
            }
        }
        System.out.println("\n===== DOSEN PALING TUA =====");
        palingTua.cetakInfo();
    }
    public void infoDosenPalingMuda(Dosen13[] arrayOfDosen) {
        if (arrayOfDosen.length == 0) return;
        Dosen13 termuda = arrayOfDosen[0];
        for (Dosen13 dosen : arrayOfDosen) {
            if (dosen.usia < termuda.usia) {
                termuda = dosen;
            }
        }
        System.out.println("\n===== DOSEN PALING MUDA =====");
        termuda.cetakInfo();
    }
}