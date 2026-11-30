import java.util.Scanner;

public class Day90 {
static void biodata(String nama, int umur, String alamat){
    System.out.println("");
    System.out.println("Nama   : "+nama);
    System.out.println("Umur   : "+umur);
    System.out.println("Alamat : "+alamat);
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Masukkan Nama   : ");
String nama = sc.nextLine();
System.out.print("Masukkan Umur   : ");
int umur = sc.nextInt();
sc.nextLine();
System.out.print("Masukkan Alamat : ");
String alamat = sc.nextLine();

biodata(nama, umur, alamat);

sc.close();

}
}
