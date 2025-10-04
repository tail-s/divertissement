import java.io.*;
import java.util.*;

/**
 *
 */
class Main {
    public static int stoi(String str) { return Integer.parseInt(str); }
    public static long stol(String str) { return Long.parseLong(str); }

    public static StringBuilder sb;
    public static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        sb = new StringBuilder();

        long N = stol(br.readLine());
        long left = 0, right = N, ans = Long.MAX_VALUE;
        while (left <= right) {
            long mid = (left + right) / 2;
            if (Math.pow(mid, 2) >= N) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        sb.append(ans);
        bw.write(sb.toString());

        bw.flush();
        bw.close();
        br.close();
    }
}