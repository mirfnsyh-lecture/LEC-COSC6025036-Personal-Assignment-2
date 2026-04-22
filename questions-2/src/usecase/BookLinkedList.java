package usecase;

public class BookLinkedList {
    private class Node {
        String bookCode;
        String title;
        String author;
        Node next;

        Node(String bookCode, String title, String author) {
            this.bookCode = bookCode;
            this.title = title;
            this.author = author;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public BookLinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Operasi Tambah Buku
    public void push(String bookCode, String title, String author) {
        Node newNode = new Node(bookCode, title, author);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // Operasi Hapus Buku
    public void pop() {
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        if (head.next == null) {
            head = null;
        } else {
            Node current = head;
            while (current.next.next != null) {
                current = current.next;
            }
            current.next = null;
        }

        size--;
        System.out.println("Data berhasil dihapus!");
    }

    // Operasi Cari Buku
    public void search(String bookCode) {
        if (head == null) {
            System.out.println("Buku tidak ditemukan.");
            return;
        }

        Node current = head;
        while (current != null) {
            if (current.bookCode.equalsIgnoreCase(bookCode)) {
                System.out.println("Detail Buku:");
                System.out.println("Kode   : " + current.bookCode);
                System.out.println("Judul  : " + current.title);
                System.out.println("Penulis: " + current.author);
                return;
            }

            current = current.next;
        }

        System.out.println("Buku tidak ditemukan.");
    }

    // Operasi Tampilkan Semua Buku
    public void displayAll() {
        if (head == null) {
            System.out.println("Daftar Buku Kosong.");
            System.out.println("Total Buku: 0");
            return;
        }

        System.out.println("Daftar Buku:");
        Node current = head;
        while (current != null) {
            System.out.printf("Kode: %s | Judul: %s | Penulis: %s\n",
                    current.bookCode, current.title, current.author);
            current = current.next;
        }

        System.out.println("Total Buku: " + size);
    }

    public int getSize() {
        return size;
    }
}
