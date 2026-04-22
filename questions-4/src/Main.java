import usecase.Queue;
import usecase.Stack;
import usecase.Node;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Queue antrian = new Queue();
        Stack riwayat = new Stack();
        Scanner scanner = new Scanner(System.in);
        int menu = 0;

        do {
            System.out.println("\n===== SISTEM KASIR TOKO =====");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Lihat Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih Menu: ");

            try {
                menu = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                menu = 0;
            }

            switch (menu) {
                case 1:
                    // Validasi jumlah data maximal 5
                    if (antrian.getSize() >= 5) {
                        System.out.println("Antrian sudah penuh! (Maksimal 5 orang)");
                        break;
                    }

                    System.out.print("Masukkan Nomor Antrian: ");
                    String nomor = scanner.nextLine();
                    System.out.print("Masukkan Nama Pelanggan: ");
                    String nama = scanner.nextLine();
                    System.out.print("Masukkan Total Belanja: ");
                    int total = 0;
                    try {
                        total = Integer.parseInt(scanner.nextLine());
                    } catch (Exception e) {
                    }

                    antrian.enqueue(nomor, nama, total);
                    break;

                case 2:
                    Node servedNode = antrian.dequeue();
                    if (servedNode != null) {
                        System.out.println(
                                "Melayani pelanggan " + servedNode.namaPelanggan + " (Nomor Antrian: "
                                        + servedNode.nomorAntrian + ")");
                        riwayat.push(servedNode);
                        System.out.println(
                                "Nomor Antrian " + servedNode.nomorAntrian
                                        + " selesai dan disimpan ke riwayat.");
                    }
                    break;

                case 3:
                    antrian.display();
                    break;

                case 4:
                    riwayat.display();
                    break;

                case 5:
                    System.out.println("Terima kasih telah menggunakan sistem ini.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia.");
            }
        } while (menu != 5);

        scanner.close();
    }
}
