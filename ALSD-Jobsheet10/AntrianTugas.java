public class AntrianTugas {
    KRSMahasiswa[] data;
    int front, rear, size, max, selesaiKRS;
    
    public AntrianTugas (int max){
        this.max = max;
        this.data = new KRSMahasiswa[max];
        front = 0; 
        rear = -1;
        size = 0;
    } 

    public boolean isEmpty(){
        if (size == 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isFull(){
        if (size == max) {
            return true;
        } else {
            return false;
        }
    }
    public void clear(){
        if (!isEmpty()) {
            front = rear = -1;
            size = 0;
            System.out.println("Antrian berhasil dikosongkan");
        } else {
            System.out.println("Antrian masih kosong");
        }
    }
    public void tambahAntrian(KRSMahasiswa mhs){
        if (isFull()) {
            System.out.println("Antrian penuh, tidak dapat menambah mahasiswa.");
            return;
        } 
        rear = (rear + 1) % max;
        data[rear] = mhs;
        size++;
        System.out.println(mhs.nama + " berhasil dimasukkan ke antrian.");
    }
    public void layaniProsesKRS(){
        if (size < 2) {
            System.out.println("Antrian kurang dari 2. Minimal dua mahasiswa untuk proses KRS");
            return;
        } 
        System.out.println("Memproses KRS");
        System.out.println("NIM - NAMA - KELAS - PRODI");
        for (int i = 0; i < 2; i++){
            data[front].tampilkanData();
            front = (front + 1) % max;
            size--;
            selesaiKRS++;
        }
    }
    public void tampilkanSemua(){
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        } 
        System.out.println("Daftar mahasiswa dalam Antrian: ");
        System.out.println("NIM - NAMA - PRODI - KELAS");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % max;
            System.out.print((i + 1) + ". ");
            data[index].tampilkanData();
        }
    }
    public void tampilkan2AntrianTerdepan(){
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        } 
        System.out.println("Daftar mahasiswa dalam 2 Antrian terdepan");
        System.out.println("NIM - NAMA - PRODI - KELAS");
        for (int i = 0; i < 2; i++) {
            int index = (front + i) % max;
            System.out.print((i + 1) + ". ");
            data[index].tampilkanData();
        }
    }
    public void tampilkanAntrianPalingAkhir(){
        if (!isEmpty()) {
            System.out.println("Antrian paling belakang");
            System.out.println("NIM - NAMA - PRODI - KELAS");
            data[rear].tampilkanData();
        } else {
            System.out.println("Antrian kosong");
        }
    }
    public int getJumahAntrian(){
        return size;
    }
    public int selesaiProsesKRS(){
        return selesaiKRS;
    }
    public int belumProsesKRS(){
        return 30 - selesaiKRS;
    }
}
