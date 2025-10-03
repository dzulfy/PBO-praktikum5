import java.util.Scanner;
import models.Mahasiswa;
import models.Nilai;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("NPM            : ");
        String npm = input.nextLine();

        System.out.print("Nama Mahasiswa : ");
        String nama = input.nextLine();

        System.out.print("Nilai Kehadiran: ");
        double hadir = input.nextDouble();

        System.out.print("Nilai Tugas    : ");
        double tugas = input.nextDouble();

        System.out.print("Nilai UTS      : ");
        double uts = input.nextDouble();

        System.out.print("Nilai UAS      : ");
        double uas = input.nextDouble();

        Mahasiswa mhs = new Mahasiswa(npm, nama);
        Nilai nilai = new Nilai(hadir, tugas, uts, uas);

        double nilaiAkhir = nilai.hitungNilaiAkhir();
        String grade = nilai.getGrade();
        String keterangan = nilai.getKeterangan();

        System.out.println("\n===== DATA INPUT =====");
        System.out.println("NPM            : " + mhs.getNpm());
        System.out.println("Nama Mahasiswa : " + mhs.getNama());
        System.out.println("Nilai Kehadiran: " + hadir);
        System.out.println("Nilai Tugas    : " + tugas);
        System.out.println("Nilai UTS      : " + uts);
        System.out.println("Nilai UAS      : " + uas);

        System.out.println("\n===== HASIL PERHITUNGAN =====");
        System.out.println("Nilai Rata-rata: " + nilaiAkhir);
        System.out.println("Grade          : " + grade);
        System.out.println("Keterangan     : " + keterangan);

        input.close();
    }
}
