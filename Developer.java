import java.util.*;

public class Developer {
    String nama;
    List<Tugas> daftarTugas = new ArrayList<>();

    public Developer(String nama) {
        this.nama = nama;
    }

    public void tambahTugas(Tugas t) {
        daftarTugas.add(t);
    }

    public int hitungTotalJam() {
        int total = 0;
        for (Tugas t : daftarTugas) {
            total += t.estimasiJam;
        }
        return total;
    }

    public double progress() {
        if (daftarTugas.isEmpty()) return 0;
        int selesai = 0;
        for (Tugas t : daftarTugas) {
            if (t.status) selesai++;
        }
        return (selesai * 100.0) / daftarTugas.size();
    }
}
