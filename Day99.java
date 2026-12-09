import java.util.Scanner;

public class Day99 {
static boolean cekPrima(int n, int i){
    if (n < 2){
        return false;
    }
    if (i == n){
        return true;
    }
    if (n % i == 0){
        return false;
    }
    return cekPrima(n, i + 1);
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Masukkan N : ");
int n = sc.nextInt();

for (int i = 1; i <= n; i++){
    if (cekPrima(i, 2)){
        System.out.print(i+" ");
    }
}


}
}
