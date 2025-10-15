import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEM MANAJEMEN PROYEK IT ===");
        System.out.print("Masukkan nama proyek: ");
        String namaProyek = sc.nextLine();
        Proyek proyek = new Proyek(namaProyek);

        System.out.print("Masukkan jumlah developer: ");
        int jumlahDev = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < jumlahDev; i++) {
            System.out.println("\nDeveloper ke-" + (i + 1));
            System.out.print("Nama developer: ");
            String namaDev = sc.nextLine();
            Developer dev = new Developer(namaDev);

            System.out.print("Masukkan jumlah tugas untuk " + namaDev + ": ");
            int jumlahTugas = sc.nextInt();
            sc.nextLine();

            for (int j = 0; j < jumlahTugas; j++) {
                System.out.println("  Tugas ke-" + (j + 1));
                System.out.print("  Judul tugas: ");
                String judul = sc.nextLine();
                System.out.print("  Estimasi jam: ");
                int jam = sc.nextInt();
                sc.nextLine();

                Tugas tugas = new Tugas(judul, jam);

                System.out.print("  Apakah tugas sudah selesai? (y/n): ");
                String status = sc.nextLine();
                if (status.equalsIgnoreCase("y")) {
                    tugas.selesaikanTugas();
                }

                dev.tambahTugas(tugas);
            }

            proyek.tambahDeveloper(dev);
        }

        proyek.tampilkanStatusProyek();

        Developer palingProduktif = proyek.cariPalingProduktif();
        if (palingProduktif != null) {
            System.out.println("\n=== DEVELOPER PALING PRODUKTIF ===");
            System.out.println("Nama: " + palingProduktif.nama);
            System.out.printf("Progress: %.2f%%\n", palingProduktif.progress());
        } else {
            System.out.println("\nTidak ada developer dalam proyek ini.");
        }

        sc.close();
    }
}
