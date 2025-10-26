public class SLLTugas {
    NodeTugas head;
    NodeTugas tail;
    int size, max;

    public SLLTugas(int max){
        this.max=max;
        size = 0;
    }
    
    public boolean isEmpty(){
        return (head == null);
    }
    public boolean isFull(){
        return size >= max;
    }
    public void kosongkanAntrian(){
        if (isEmpty()) {
            System.out.println("Antrian masih kosong.");
        } else {
            NodeTugas temp = head = null;
            size = 0;
            System.out.println("Antrian berhasil dikosongkan.");
        }
    }
    public void tambahkanAntrian(MahasiswaTugas input){
        if (isFull()) {
            System.out.println("Antrian sudah penuh");
            return;
        }
        NodeTugas ndInput = new NodeTugas(input, null);
        if (isEmpty()) {
            head = ndInput;
            tail = ndInput;
        } else {
            tail.next = ndInput;
            tail = ndInput;
        }
        size++;
    }
    public void MemanggilAntrian(){
        if (isEmpty()) {
            System.out.println("Antrian masih kosong.");
        } else {
            System.out.println("Mahasiswa yang dipanggil: ");
            head.data.tampilInformasi();
            head = head.next;
            if (head == null) {
                tail = null;
                size--;
            }
        }
    }
    public void tampilkanAntrianDepanDanAkhir(){
        if (!isEmpty()) {
            System.out.println("Mahasiswa di Antrian Terdepan: ");
            head.data.tampilInformasi();
            System.out.println("Mahasiswa di Antrian Terakhir:");
            tail.data.tampilInformasi();
        } else {
            System.out.println("Antrian kosong.");
        }
    }
    public void tampilkanJumlahAntrian(){
        System.out.println("Jumlah mahasiswa dalam antrian: " + size);
    }
    public void tampilkanSemua(){
        if (!isEmpty()) {
            NodeTugas tmp = head;
            System.out.println();
            while (tmp != null) {
                tmp.data.tampilInformasi();
                tmp = tmp.next;
            }
            System.out.println("");
        }
    }
}
