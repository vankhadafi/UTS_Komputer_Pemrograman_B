import java.util.*;

public class Tugas {
    String judul;
    boolean status;
    int estimasiJam;

    public Tugas(String judul, int estimasiJam) {
        this.judul = judul;
        this.estimasiJam = estimasiJam;
        this.status = false;
    }

    public void selesaikanTugas() {
        this.status = true;
    }
}
