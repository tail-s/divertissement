import java.io.*;
import java.math.BigInteger;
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

        int N = stoi(br.readLine());
        st = new StringTokenizer(br.readLine());
        int result = stoi(st.nextToken());
        while (st.hasMoreTokens()) {
            result ^= stoi(st.nextToken());
        }
        sb.append(result == 0 ? "cubelover" : "koosaga");       

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}