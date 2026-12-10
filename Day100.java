import java.util.Scanner;

public class Day100 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Masukkan batas N : ");
int n = sc.nextInt();

System.out.println("Genap");
for (int i = 1; i <= n; i++){
    if (i % 2 == 0){
        System.out.print(i+" ");
    }
}

System.out.println("\n");

System.out.println("Ganjil");
for (int i = 1; i <= n; i++){
    if (i % 2 != 0){
        System.out.print(i+" ");
    }
}
}
}
