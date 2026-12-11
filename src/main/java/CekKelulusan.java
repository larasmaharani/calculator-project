public class CekKelulusan {

    public static void main(String[] args) {
        cekNilai(20);
        cekNilai(70);
        cekNilai(90);
        cekNilai(100);
        cekNilai(150);
    }

    public static void cekNilai(int nilai) {
        if (nilai < 0 || nilai > 100) {
            System.out.println("Nialai " + nilai + " : Tidak Valid");
        } else if (nilai >= 70) {
            System.out.println("Nilai " + nilai + " : Lulus");
        } else {
            System.out.println("Nilai " + nilai + " : Tidak Lulus");
        }
    }
}
