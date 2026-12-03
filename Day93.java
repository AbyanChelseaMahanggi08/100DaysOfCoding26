
import java.util.Scanner;

public class Day93 {
static void cekAngka (int angka){
if (angka % 2 == 0){
    System.out.println("Bilangan Genap");
}
else {
    System.out.println("Bilangan Ganjil");
}
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Masukkan Angka : ");
int angka = sc.nextInt();

cekAngka(angka);


}
}
