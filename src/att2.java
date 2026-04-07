import java.util.Scanner;

public class att2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        int[] z = new int[n * 2];
        int k = 0;


        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            z[k] = x[i];
            k++;
        }


        for (int i = 0; i < n; i++) {
            y[i] = sc.nextInt();

            boolean repetido = false;

            for (int j = 0; j < k; j++) {
                if (y[i] == z[j]) {
                    repetido = true;
                    break;
                }
            }


            if (!repetido) {
                z[k] = y[i];
                k++;
            }
        }

     
        for (int i = 0; i < k; i++) {
            System.out.print(z[i] + " ");
        }
    }
}