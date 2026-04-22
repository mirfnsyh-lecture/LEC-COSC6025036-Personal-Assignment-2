import usecase.BookLinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookLinkedList library = new BookLinkedList();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SISTEM DATA BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Lihat Semua Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                choice = 0;
            }

            switch (choice) {
                case 1:
                    String code, title, author;
                    while (true) {
                        System.out.print("Masukkan Kode Buku: ");
                        code = scanner.nextLine();
                        if (code.length() <= 5) break;
                        System.out.println("Validasi Gagal: Kode Buku maksimal 5 karakter!");
                    }
                    
                    System.out.print("Masukkan Judul: ");
                    title = scanner.nextLine();
                    System.out.print("Masukkan Penulis: ");
                    author = scanner.nextLine();
                    
                    library.push(code, title, author);
                    System.out.println("Data berhasil ditambahkan!");
                    
                    if (library.getSize() < 5) {
                        System.out.println("(Catatan: Minimal data disarankan adalah 5 buku. Saat ini: " + library.getSize() + ")");
                    }
                    break;

                case 2:
                    library.pop();
                    break;

                case 3:
                    System.out.print("Masukkan Kode Buku: ");
                    code = scanner.nextLine();
                    library.search(code);
                    break;

                case 4:
                    library.displayAll();
                    break;

                case 5:
                    System.out.println("Keluar dari program...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
                    break;
            }
        } while (choice != 5);

        scanner.close();
    }
}
