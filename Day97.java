import java.util.Scanner;

public class Day97 {
static int jumlah(int angka){
    if (angka == 0){
        return 0;
    }
    return angka + jumlah(angka  - 1);
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Masukkan Nilai N : ");
int n = sc.nextInt();

System.out.println("Hasil : "+jumlah(n));


}
}
