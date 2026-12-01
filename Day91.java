
import java.util.Scanner;

public class Day91 {
static double rataRata (double a, double b, double c) {
    return (a + b + c) / 3;
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Masukkan Nilai Pertama : ");
double a = sc.nextDouble();
System.out.print("Masukkan Nilai Kedua   : ");
double b = sc.nextDouble();
System.out.print("Masukkan Nilai Ketiga  : ");
double c = sc.nextDouble();

System.out.println("Nilai Rata-rata : "+rataRata(a, b, c));

sc.close();

}
}
