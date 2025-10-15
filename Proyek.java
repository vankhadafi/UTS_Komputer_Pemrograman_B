import java.util.*;

public class Proyek {
    String namaProyek;
    List<Developer> tim = new ArrayList<>();

    public Proyek(String namaProyek) {
        this.namaProyek = namaProyek;
    }

    public void tambahDeveloper(Developer d) {
        tim.add(d);
    }

    public void tampilkanStatusProyek() {
        System.out.println("\n=== STATUS PROYEK: " + namaProyek + " ===");
        for (Developer d : tim) {
            System.out.println("Developer: " + d.nama);
            System.out.println("  Total Jam: " + d.hitungTotalJam());
            System.out.printf("  Progress: %.2f%%\n", d.progress());
        }
    }

    public Developer cariPalingProduktif() {
        if (tim.isEmpty()) return null;

        Developer terbaik = tim.get(0);
        for (Developer d : tim) {
            if (d.progress() > terbaik.progress()) {
                terbaik = d;
            }
        }
        return terbaik;
    }
}
