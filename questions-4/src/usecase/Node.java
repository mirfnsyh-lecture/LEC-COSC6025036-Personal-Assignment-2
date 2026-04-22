package usecase;

public class Node {
    public String nomorAntrian;
    public String namaPelanggan;
    public int totalBelanja;
    public Node next;

    public Node(String nomorAntrian, String namaPelanggan, int totalBelanja) {
        this.nomorAntrian = nomorAntrian;
        this.namaPelanggan = namaPelanggan;
        this.totalBelanja = totalBelanja;
        this.next = null;
    }

    @Override
    public String toString() {
        return String.format("Nomor: %s | Pelanggan: %s | Total: %d", nomorAntrian, namaPelanggan, totalBelanja);
    }
}
