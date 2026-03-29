import java.util.Scanner;

class Mahasiswa {
    String nim;
    String nama;
    int nilai;
    char grade;

    void hitungGrade() {
        if (nilai >= 80 && nilai <= 100) {
            grade = 'A';
        } else if (nilai >= 70) {
            grade = 'B';
        } else if (nilai >= 60) {
            grade = 'C';
        } else if (nilai >= 50) {
            grade = 'D';
        } else if (nilai >= 0) {
            grade = 'E';
        } else {
            grade = '-';
        }
    }

    void tampilData() {
        System.out.println("NIM  : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("Nilai: " + nilai);
        System.out.println("Grade: " + grade);
        System.out.println("=====================================");
    }
}

public class NilaiMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlah;
        System.out.print("Masukkan jumlah mahasiswa: ");
        jumlah = input.nextInt();
        input.nextLine();

        Mahasiswa[] mhs = new Mahasiswa[jumlah];

        int totalNilai = 0;
        int lulus = 0;
        int tidakLulus = 0;
        int a = 0, b = 0, c = 0, d = 0, e = 0;

        for (int i = 0; i < jumlah; i++) {
            mhs[i] = new Mahasiswa();

            System.out.println("\nData Mahasiswa ke-" + (i + 1));
            System.out.print("NIM  : ");
            mhs[i].nim = input.nextLine();

            System.out.print("Nama : ");
            mhs[i].nama = input.nextLine();

            System.out.print("Nilai: ");
            mhs[i].nilai = input.nextInt();
            input.nextLine();

            if (mhs[i].nilai < 0 || mhs[i].nilai > 100) {
                System.out.println("Input nilai anda salah");
                continue;
            }

            mhs[i].hitungGrade();
            totalNilai += mhs[i].nilai;

            switch (mhs[i].grade) {
                case 'A':
                    a++;
                    lulus++;
                    break;
                case 'B':
                    b++;
                    lulus++;
                    break;
                case 'C':
                    c++;
                    lulus++;
                    break;
                case 'D':
                    d++;
                    tidakLulus++;
                    break;
                case 'E':
                    e++;
                    tidakLulus++;
                    break;
            }
        }

        System.out.println("\n===== DATA MAHASISWA =====");
        for (int i = 0; i < jumlah; i++) {
            if (mhs[i] != null)
                mhs[i].tampilData();
        }

        double rata = (double) totalNilai / jumlah;

        System.out.println("Jumlah Mahasiswa : " + jumlah);
        System.out.println("Jumlah Mahasiswa yg Lulus : " + lulus);
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus : " + tidakLulus);
        System.out.println("Jumlah Mahasiswa dengan Nilai A : " + a);
        System.out.println("Jumlah Mahasiswa dengan Nilai B : " + b);
        System.out.println("Jumlah Mahasiswa dengan Nilai C : " + c);
        System.out.println("Jumlah Mahasiswa dengan Nilai D : " + d);
        System.out.println("Jumlah Mahasiswa dengan Nilai E : " + e);
        System.out.println("Rata-rata nilai mahasiswa : " + rata);
    }
}