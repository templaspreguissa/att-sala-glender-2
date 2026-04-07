import java.util.Scanner;
public class att1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] ordem = new int[n];
        for (int i = 0; i < n; i++) {
            ordem[i] = sc.nextInt();
        }
        for (int e = n - 1; e > 0; e--) {
            System.out.println(ordem[e]);
        }
    }}
