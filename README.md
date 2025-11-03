import java.util.Scanner;

public class SoalSulit2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);              <------------ Scanner Lagiiii

        //Input ukuran matriks                                    <-------- untuk menentukan ukuran matriks (seperti 2 x 2 atau 3 x 3, dll)
        System.out.print("Masukkan jumlah baris: ");
        int baris = input.nextInt();
        System.out.print("Masukkan jumlah kolom: ");
        int kolom = input.nextInt();


        int[][] matriksA = new int[baris][kolom];                  <------------- untuk menyatakan adanya 2 matriks dan 1 hasil (seperti variabel lah menurut saya)
        int[][] matriksB = new int[baris][kolom];
        int[][] hasil = new int[baris][kolom];

        // Input Angka matriks 1                                      <----------- Mulai untuk memasukkan angka untuk matriks pertama, menggunakan 2 for karena memasukkannya bergantian (ada beberapa bagian yang perlu diisi)
        System.out.println("Masukkan Angka Matriks Pertama:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("A [" + i + "][" + j + "] = ");
                matriksA[i][j] = input.nextInt();
            }
        }

        // Input Angka matriks 2                                    <----------- Mulai untuk memasukkan angka untuk matriks kedua, menggunakan 2 for juga karena memasukkannya bergantian (ada beberapa bagian yang perlu diisi)
        System.out.println("Masukkan Angka Matriks Kedua:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("B [" + i + "][" + j + "] = ");
                matriksB[i][j] = input.nextInt();
            }
        }

        // Proses penjumlahan matriks                            <------------- Untuk menjumlahkan kedua matriks
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasil[i][j] = matriksA[i][j] + matriksB[i][j];
            }
        }

        // Tampilkan hasil penjumlahan                                <------------ Untuk menampilkan hasil matriks
        System.out.println("Hasil Penjumlahan Matriks : ");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(hasil[i][j] + "   ");              <-------- ini jangan lupa biar bentuknya seperti matriks
            }
            System.out.println();                                <------------- Jangan lupa ini, supaya bentuknya seperti Matriks
        }

        input.close();             <----------------------- Cara kerja program ini, pertama tentukan ukutan matriks, lalu masukkan angka untuk kedua matriks, lalu perhitungan kedua matriks dan terakhir penampilan hasilnya
    }
}<img width="1920" height="1200" alt="Screenshot 2025-11-03 143448" src="https://github.com/user-attachments/assets/e71bbb08-0232-4d25-b8f3-5a08b4212b70" /> <------------ SS Output


    

