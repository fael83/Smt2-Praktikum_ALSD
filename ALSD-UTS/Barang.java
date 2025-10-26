public class Barang {
    public String kode;
    public String nama;
    public int stok, terjual;
    public int harga;

    public Barang(String kode, String nama, int stok, int harga2){
        this.kode = kode;
        this.nama = nama;
        this.stok = stok;
        this.harga = harga2;
        this.terjual = 0;
    }
    public double totalHarga(){
        return stok * harga;
    }
    public Barang(){

    }
    public void tampil(){
        System.out.println(kode + "    " + nama + "  " + stok + "         " +harga);
    }
}