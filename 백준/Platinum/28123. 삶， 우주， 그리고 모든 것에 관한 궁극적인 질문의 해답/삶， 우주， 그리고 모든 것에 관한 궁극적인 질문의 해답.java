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

        st = new StringTokenizer(br.readLine());
        long n = stol(st.nextToken());
        long k = stol(st.nextToken());
        int x = stoi(st.nextToken());
        sb.append(n - 3 * (k - 1) - ((long)Math.ceil(Math.sqrt(x)) - 1));

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}