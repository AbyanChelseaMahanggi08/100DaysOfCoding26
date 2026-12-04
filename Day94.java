import java.util.Scanner;

public class Day94 {
static void perkenalan(String nama, int umur){
    System.out.println("Perkenalkan nama saya "+nama+", Umur saya "+umur+" Tahun");
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Masukkan nama : ");
String nama = sc.nextLine();
System.out.print("Masukkan umur : ");
int umur = sc.nextInt();

perkenalan(nama, umur);

}
}
