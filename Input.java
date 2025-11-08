import java.util.Scanner;

public class Input {
    public static void main(String[] args){

        String nama;
        float angka;
        float harga_baju;
        Scanner input = new Scanner(System.in); // Panggil library scanner di dalam main

        System.out.print("Masukkan identitas diri: ");
        nama = input.nextLine();
        System.out.print("Masukkan angka kamu: ");
        angka = input.nextFloat();
        System.out.print("Masukkan harga baju kamu: ");
        harga_baju = input.nextFloat();
        System.out.println("Nama kamu = " + nama);
        System.out.println("Angka kamu = " + angka);
        System.out.printf("harga baju = %.2f%n", harga_baju);
        input.close();

    }
}
