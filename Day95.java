
import java.util.Scanner;

public class Day95 {
static double penjumlahan(double angka1, double angka2){
    return angka1 + angka2;
}
static double pengurangan(double angka1, double angka2){
    return angka1 - angka2;
}
static double perkalian(double angka1, double angka2){
    return angka1 * angka2;
}
static double pembagian(double angka1, double angka2){
    return angka1 / angka2;
}

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Masukkan Angka Pertama : ");
double angka1 = sc.nextDouble();
System.out.print("Masukkan Angka Kedua   : ");
double angka2 = sc.nextDouble();

System.out.println("\n=========== HASIL ===========");

System.out.println("Penjumlahan : "+penjumlahan(angka1, angka2));
System.out.println("Pengurangan : "+pengurangan(angka1, angka2));
System.out.println("Perkalian   : "+perkalian(angka1, angka2));

if (angka2 != 0){
    System.out.println("Pembagian   : "+pembagian(angka1, angka2));
}
else {
    System.out.println("Pembagian   : Tidak bisa dibagi dengan 0");
}


}
}
