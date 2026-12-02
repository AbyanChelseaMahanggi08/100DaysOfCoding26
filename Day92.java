import java.util.Scanner;

public class Day92 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Masukkan Nilai : ");
double nilai = sc.nextDouble();

System.out.println("Nilai yang diinput : "+ nilai);
System.out.println("Ceil  : "+Math.ceil(nilai));
System.out.println("Floor : "+Math.floor(nilai));
System.out.println("Round : "+Math.round(nilai));


} 
}
