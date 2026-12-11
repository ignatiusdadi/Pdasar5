import java.util.Scanner;

public class Tugas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int jumlah;
        String nim, nama, jurusan, kelas, mataKuliah;
        double nilaiAkhir;
        String daftarData = "";

        System.out.print("Masukkan jumlah data mahasiswa : ");
        jumlah = Integer.parseInt(input.nextLine());

        for (int i = 1; i <= jumlah; i++) {
            System.out.println("\n--- Input Data Mahasiswa ke-" + i + " ---");
            System.out.print("NIM         : ");
            nim = input.nextLine();
            System.out.print("Nama        : ");
            nama = input.nextLine();
            System.out.print("Jurusan     : ");
            jurusan = input.nextLine();
            System.out.print("Kelas       : ");
            kelas = input.nextLine();
            System.out.print("Mata Kuliah : ");
            mataKuliah = input.nextLine();
            System.out.print("Nilai Akhir : ");
            nilaiAkhir = Double.parseDouble(input.nextLine());

            daftarData += "\nData Mahasiswa ke-" + i + "\n"
                    + "NIM         : " + nim + "\n"
                    + "Nama        : " + nama + "\n"
                    + "Jurusan     : " + jurusan + "\n"
                    + "Kelas       : " + kelas + "\n"
                    + "Mata Kuliah : " + mataKuliah + "\n"
                    + "Nilai Akhir : " + nilaiAkhir + "\n";
        }
        
        System.out.println("       DATA NILAI TUGAS MAHASISWA         ");
        System.out.print(daftarData);

        input.close();
    }
}