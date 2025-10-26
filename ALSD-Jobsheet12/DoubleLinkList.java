public class DoubleLinkList {
    Node01 head;
    Node01 tail;
    int size;

    public DoubleLinkList(){
        head = null;
        tail = null;
        size = 0;
    }

    public boolean isEmpty(){
        return head == null;
    }

    public void addFirst(Mahasiswa01 data){
       Node01 newNode = new Node01(data);
       if (isEmpty()) {
            head = tail = newNode;
       } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
       }
       size++;
    }

    public void addLast(Mahasiswa01 data){
        Node01 newNode = new Node01(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    public void insertAfter(String keyNim, Mahasiswa01 data){
        Node01 current = head;

        // Cari node dengan nim = key
        while (current != null && !current.data.nim.equals(keyNim)) {
            current = current.next;
        }
        if (current == null) {
            System.out.println("Node dengan NIM " + keyNim + " tidak ditemukan.");
            return;
        }
        Node01 newNode= new Node01(data);

        // Jika current adalah tail, cukup tambahkan di akhir
        if (current == tail) {
            current.next = newNode;
            newNode.prev = current;
            tail = newNode;
        } else {
            // Sisipkan di tengah
            newNode.next = current.next;
            newNode.prev = current;
            current.next.prev = newNode;
            current.next = newNode;
        }
        System.out.println("Node berhasil disispkan setelah NIM " + keyNim);
        size++;
    }

    public void print(){
        if (isEmpty()) {
            System.out.println("Warning: Linked list masih kosong, tidak ada data untuk ditampilkan.");
        }
        Node01 current = head;
        while (current != null) {
            current.data.tampil();
            current = current.next;
        }
    }

    public Mahasiswa01 search(String nim) {
        Node01 current = head;
        while (current != null) {
            if (current.data.nim.equalsIgnoreCase(nim)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    
    
    public void removeFirst() {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong, tidak dapat dihapus!");
            return;
        }
        Mahasiswa01 dataDihapus = head.data;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        System.out.println("Data sudah berhasil dihapus. Data yang dihapus adalah ");
        dataDihapus.tampil();
        size--;
    }

    public void removeLast() {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong, tidak dapat dihapus!");
            return;
        } 
        Mahasiswa01 dataDihapus = tail.data;
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        System.out.println("Data sudah berhasil dihapus. Data yang dihapus adalah " );
        dataDihapus.tampil();
        size--;
    }

    public void add(int index, Mahasiswa01 data) {
        if (index < 0 || index > size) {
            System.out.println("Indeks tidak valid!");
            return;
        }

        if (index == 0) {
            addFirst(data);
            return;
        }

        if (index == size) {
            addLast(data);
            return;
        }

        Node01 newNode = new Node01(data);
        Node01 current = head;

        // Iterasi sampai ke node sebelum posisi index
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        // Sisipkan node di tengah
        newNode.next = current.next;
        newNode.prev = current;
        current.next.prev = newNode;
        current.next = newNode;

        size++;
        System.out.println("Data berhasil ditambahkan pada indeks ke-" + index);
    }
    public void removeAfter(String keyNim) {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong, tidak dapat menghapus.");
            return;
        }
        Node01 current = head;
        while (current != null && !current.data.nim.equals(keyNim)) {
            current = current.next;
        }
        if (current == null) {
            System.out.println("Node dengan NIM " + keyNim + " tidak ditemukan.");
            return;
        }
        if (current.next == null) {
            System.out.println("Tidak ada node setelah NIM " + keyNim + " yang bisa dihapus.");
            return;
        }

        Node01 nodeToDelete = current.next;
        Mahasiswa01 dataDihapus = nodeToDelete.data;

        if (nodeToDelete == tail) {
            current.next = null;
            tail = current;
        } else {
            current.next = nodeToDelete.next;
            nodeToDelete.next.prev = current;
        }

        size--;
        System.out.println("Node setelah NIM " + keyNim + " berhasil dihapus. Data yang dihapus:");
        dataDihapus.tampil();
    }

    public void remove(int index) {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong, tidak dapat menghapus.");
            return;
        }

        if (index < 0 || index >= size) {
            System.out.println("Indeks tidak valid! Harus antara 0 dan " + (size - 1));
            return;
        }

        Mahasiswa01 dataDihapus;

        if (index == 0) {
            dataDihapus = head.data;
            removeFirst();
            return;
        }

        if (index == size - 1) {
            dataDihapus = tail.data;
            removeLast();
            return;
        }

        Node01 current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        dataDihapus = current.data;
        current.prev.next = current.next;
        current.next.prev = current.prev;
        size--;
        System.out.println("Node pada indeks ke-" + index + " berhasil dihapus. Data yang dihapus:");
        dataDihapus.tampil();
    }

    public void getFirst() {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong.");
        } else {
            System.out.println("Data pada node pertama:");
            head.data.tampil();
        }
    }

    public void getLast() {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong.");
        } else {
            System.out.println("Data pada node terakhir:");
            tail.data.tampil();
        }
    }

    public void getIndex(int index) {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong.");
            return;
        }

        if (index < 0 || index >= size) {
            System.out.println("Indeks tidak valid! Harus antara 0 dan " + (size - 1));
            return;
        }

        Node01 current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        System.out.println("Data pada indeks ke-" + index + ":");
        current.data.tampil();
    }

    public int getSize(){
        return size;
    }

    public void printSize(){
        System.out.println("Jumlah data: " + size);
    }
}