package usecase;

public class Queue {
    private Node head, tail;
    private int size;

    public Queue() {
        this.head = this.tail = null;
        this.size = 0;
    }

    /**
     * Operasi Enqueue: Menambahkan data pelanggan ke akhir antrian.
     */
    public void enqueue(String nomor, String nama, int total) {
        Node newNode = new Node(nomor, nama, total);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
        System.out.println("Data pelanggan " + nama + " berhasil ditambahkan ke antrian.");
    }

    /**
     * Operasi Dequeue: Mengambil data pelanggan dari awal antrian (FIFO).
     */
    public Node dequeue() {
        if (head == null) {
            System.out.println("Antrian kosong!");
            return null;
        }

        Node temp = head;
        head = head.next;
        if (head == null) {
            tail = null;
        }

        size--;
        return temp;
    }

    /**
     * Menampilkan seluruh isi antrian.
     */
    public void display() {
        if (head == null) {
            System.out.println("Antrian saat ini: [Kosong]");
            return;
        }

        System.out.println("Daftar Antrian:");
        Node current = head;
        while (current != null) {
            System.out.println("- " + current);
            current = current.next;
        }
    }

    public int getSize() {
        return size;
    }
}
