import java.util.Scanner;

public class SoalSulit2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Input ukuran matriks
        System.out.print("Masukkan jumlah baris: ");
        int baris = input.nextInt();
        System.out.print("Masukkan jumlah kolom: ");
        int kolom = input.nextInt();


        int[][] matriksA = new int[baris][kolom];
        int[][] matriksB = new int[baris][kolom];
        int[][] hasil = new int[baris][kolom];

        // Input Angka matriks 1
        System.out.println("Masukkan Angka Matriks Pertama:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("A [" + i + "][" + j + "] = ");
                matriksA[i][j] = input.nextInt();
            }
        }

        // Input Angka matriks 2
        System.out.println("Masukkan Angka Matriks Kedua:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("B [" + i + "][" + j + "] = ");
                matriksB[i][j] = input.nextInt();
            }
        }

        // Proses penjumlahan matriks
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasil[i][j] = matriksA[i][j] + matriksB[i][j];
            }
        }

        // Tampilkan hasil penjumlahan
        System.out.println("Hasil Penjumlahan Matriks : ");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(hasil[i][j] + "   ");
            }
            System.out.println();
        }

        input.close();
    }
}

    

