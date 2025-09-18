import java.util.*;

public class wavetraversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] arr = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        StringBuilder sb = new StringBuilder();

        for (int col = 0; col < m; col++) {
            if (col % 2 == 0) {
                for (int row = 0; row < n; row++) {
                    sb.append(arr[row][col]).append(" ");
                }
            } else {

                for (int row = n - 1; row >= 0; row--) {
                    sb.append(arr[row][col]).append(" ");
                }
            }
        }

        System.out.println(sb.toString().trim());
    }
}
