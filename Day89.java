import java.util.Scanner;

public class Day89 {
static int hitungLuas(int panjang, int lebar) {
    int luas = panjang * lebar;
    return luas;
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Masukkan Panjang : ");
int panjang = sc.nextInt();
System.out.print("Masukkan Lebar   : ");
int lebar = sc.nextInt();

int hasil = hitungLuas(panjang, lebar);

System.out.println("Luas persegi panjang : "+hasil);

sc.close();

}

}
