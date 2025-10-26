public class MahasiswaTugas {
    String nim, nama, kelas;
    double ipk;
    public Object head;
    public MahasiswaTugas(){

    }
    public MahasiswaTugas(String nm, String nama, String kls, double ip){
        nim = nm;
        this.nama = nama;
        kelas = kls;
        ipk = ip;
    }
    public void tampilInformasi(){
        System.out.println(nama + "\t" + nim + "\t" + kelas + "\t" + ipk);
    }
}
