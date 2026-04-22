package usecase;

public class Stack {
    private Node top;
    private int size;

    public Stack() {
        this.top = null;
        this.size = 0;
    }

    /**
     * Operasi Push: Menambahkan data ke stack paling ataas.
     */
    public void push(Node node) {
        if (node == null)
            return;

        // Buat instance baru agar tidak mengganggu list lain jika Node dipakai
        Node newNode = new Node(node.nomorAntrian, node.namaPelanggan, node.totalBelanja);
        newNode.next = top;
        top = newNode;
        size++;
    }

    /**
     * Menampilkan seluruh data di dalam stack (LIFO).
     */
    public void display() {
        if (top == null) {
            System.out.println("Riwayat (Stack) saat ini: [Kosong]");
            return;
        }

        System.out.println("Daftar Riwayat Pelanggan (Stack):");
        Node current = top;
        while (current != null) {
            System.out.println("- " + current);
            current = current.next;
        }
    }

    public int getSize() {
        return size;
    }
}
