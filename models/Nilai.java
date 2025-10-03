package models;

public class Nilai {
    private double hadir;
    private double tugas;
    private double uts;
    private double uas;

    public Nilai(double hadir, double tugas, double uts, double uas) {
        this.hadir = hadir;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    public double hitungNilaiAkhir() {
        return (0.10 * hadir) + (0.20 * tugas) + (0.30 * uts) + (0.40 * uas);
    }

    public String getGrade() {
        double nilaiAkhir = hitungNilaiAkhir();
        if (nilaiAkhir >= 76 && nilaiAkhir <= 100) {
            return "A";
        } else if (nilaiAkhir >= 66) {
            return "B";
        } else if (nilaiAkhir >= 56) {
            return "C";
        } else if (nilaiAkhir >= 46) {
            return "D";
        } else {
            return "E";
        }
    }

    public String getKeterangan() {
        String grade = getGrade();
        switch (grade) {
            case "A": return "ISTIMEWA";
            case "B": return "BAIK";
            case "C": return "CUKUP";
            case "D": return "KURANG";
            default: return "KURANG SEKALI";
        }
    }
}
