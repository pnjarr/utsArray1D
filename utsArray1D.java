import java.util.Scanner;
public class utsArray1D {
    public static void main(String[] args) {
    /*
    buatlah sebuah program untuk mencari nilai terendah dari sekumpulan data. 
    user perlu memasukkan terlebih dahulu jumlah data yang diinginkan (minimal 5 data),
    kemudian nomor urutan dan nilai pada setiap datanya diisi dan disimpan dalam 
    variabel array 1 dimensi. program harus membandingkan setiap nilai yang dimasukkan
    untuk mendapatkan nilai terendah. tampilkan nilai tertinggi(?) beserta posisi indeks 
    array nya.
    */

    Scanner input = new Scanner(System.in);
    int jumlah;
    int[] data = new int[100];

    int terendah, tertinggi;
    int indeksTerendah = 0;
    int indeksTertinggi = 0;
    int pilihan;

    System.out.print("Masukkan jumlah data (minimal 5): ");
    jumlah = input.nextInt();

    if (jumlah < 5) {
    System.out.println("Jumlah data harus minimal 5!");
    } else {

    for (int i = 0; i < jumlah; i++) {
        System.out.print("Masukkan nilai data ke-" + i + " : ");
            data[i] = input.nextInt();
            }

        // Nilai awal
        terendah = data[0];
        tertinggi = data[0];

    for (int i = 1; i < jumlah; i++) {

    if (data[i] < terendah) {

        terendah = data[i];
        indeksTerendah = i;
        }

    if (data[i] > tertinggi) {

        tertinggi = data[i];
        indeksTertinggi = i;
                }
            }

    System.out.println("\n MENU HASIL ");
    System.out.println("1. Tampilkan Nilai Terendah");
    System.out.println("2. Tampilkan Nilai Tertinggi");
    System.out.println("3. Keluar");
    System.out.print("Pilih menu : ");
    pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                System.out.println("\nNilai terendah = " + terendah);
                System.out.println("Posisi indeks = " + indeksTerendah);
                break;
            case 2:
                System.out.println("\nNilai tertinggi = " + tertinggi);
                System.out.println("Posisi indeks = " + indeksTertinggi);
                break;
            case 3:
                System.out.println("Program selesai.");
                break;

            default:
                System.out.println("Pilihan tidak tersedia.");
            }
        }
    }
}