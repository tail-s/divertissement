import java.io.*;
import java.util.*;

/**
 *
 */
class Main {
    public static int stoi(String str) { return Integer.parseInt(str); }
    public static long stol(String str) { return Long.parseLong(str); }

    public static StringBuilder sb = new StringBuilder();
    public static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int[][] table = new int[30][30];

        for (int i = 0; i < 15; i++) {
            table[15][14 - i] = 1;
            table[14 - i][15] = 1 * 16;
            table[15][15 + i] = 1 * 16 * 16;
            table[15 + i][15] = 1 * 16 * 16 * 15;
            table[15][15] = 0;
        }

        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 30; j++) {
                sb.append(table[i][j]).append(" ");
            }
            sb.append("\n");
        }

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}