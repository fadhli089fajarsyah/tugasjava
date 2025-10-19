import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class case2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Queue<String> queue = new LinkedList<>();

        while (true) {
            System.out.println("\n ANTRIAN (QUEUE)");
            System.out.println("1. Tambah item ke antrian (Enqueue)");
            System.out.println("2. Hapus item dari antrian (Dequeue)");
            System.out.println("3. Tampilkan jumlah item dalam antrian");
            System.out.println("4. Lihat isi antrian");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");

            int pilihan;
            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid, masukkan angka 1-5.");
                continue;
            }

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan item: ");
                    String item = input.nextLine();
                    queue.add(item);
                    System.out.println("Item '" + item + "' ditambahkan ke antrian.");
                    break;

                case 2:
                    if (queue.isEmpty()) {
                        System.out.println("Antrian kosong, tidak ada yang dihapus.");
                    } else {
                        String removed = queue.poll();
                        System.out.println("Item '" + removed + "' dihapus dari antrian.");
                    }
                    break;

                case 3:
                    System.out.println("Jumlah item dalam antrian: " + queue.size());
                    break;

                case 4:
                    if (queue.isEmpty()) {
                        System.out.println("Antrian kosong.");
                    } else {
                        System.out.println("Isi antrian: " + queue);
                    }
                    break;

                case 5:
                    System.out.println("Program selesai.");
                    input.close();
                    return;

                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
        }
    }
}
