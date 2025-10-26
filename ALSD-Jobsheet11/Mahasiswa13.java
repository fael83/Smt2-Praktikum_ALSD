public class Mahasiswa13 {

    String nim, nama, kelas;
    double ipk;
    public Mahasiswa13(){

    }
    public Mahasiswa13(String nm, String nama, String kls, double ip){
        nim = nm;
        this.nama = nama;
        kelas = kls;
        ipk = ip;
    }
    public void tampilInformasi(){
        System.out.println(nama + "\t" + nim + "\t" + kelas + "\t" + ipk);
    }
}