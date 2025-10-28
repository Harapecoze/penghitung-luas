import java.util.Scanner;

class luas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int lanjut;
        do {
            System.out.println("Selamat datang di program penghitung luas bangun datar! Silahkan pilih program untuk dijalankan :");
            System.out.println("1. Menghitung luas persegi");
            System.out.println("2. Menghitung luas persegi panjang");
            System.out.println("3. Menghitung luas segitiga");
            System.out.println("4. Menghitung luas lingkaran");
            System.out.print("Jawaban anda : ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Panjang sisi persegi :");
                    double sisi = input.nextDouble();
                    double luas1 = luasPersegi(sisi);
                    System.out.println("Luas persegi panjang : " + luas1);
                    break;
                case 2:
                    System.out.print("Panjang persegi panjang :");
                    double panjang = input.nextDouble();
                    System.out.print("Lebar persegi panjang : ");
                    double lebar = input.nextDouble();
                    double luas2 = luasPersegi(panjang, lebar);
                    System.out.println("Luas persegi panjang : " + luas2);
                    break;
                case 3:
                    System.out.print("Alas segitiga : ");
                    double alas = input.nextDouble();
                    System.out.print("Tinggi segitiga : ");
                    double tinggi = input.nextDouble();
                    double luas3 = luasSegitiga(alas, tinggi);
                    System.out.println("Luas segitiga : " + luas3);
                    break;
                case 4:
                    System.out.print("Jari-jari lingkaran : ");
                    double jariJari = input.nextDouble();
                    double luas4 = luasLingkaran(jariJari);
                    System.out.println("Luas lingkaran : " + luas4);
                    break;
                default:
                    System.out.println("Pilihan ini tidak tersedia");
            }
            System.out.println("Apakah anda masih ingin melakukan perhitungan?");
            System.out.println("1. Ya");
            System.out.println("2. Tidak");
            System.out.print("Jawaban anda : ");
            lanjut = input.nextInt();
        } while (lanjut == 1);
        System.out.println("Terima kasih sudah menggunakan program ini!");
    }

    public static double luasSegitiga(double alas, double tinggi) {
        double segitiga = 0.5 * alas * tinggi;
        return segitiga;
    }
    public static double luasPersegi(double s) {
        double persegi = s*s;
        return persegi;
    }
    public static double luasPersegi(double panjang, double lebar) {
        double persegi = panjang * lebar;
        return persegi;
    }
    public static double luasLingkaran(double jari) {
        double lingkaran = 1;
        if (jari % 7 == 0) {
            lingkaran = (jari * jari)/7*22;
        } else {
            lingkaran = 3.14 * jari * jari;
        }
        return lingkaran;
    }
}
