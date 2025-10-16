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
        long N = stol(st.nextToken());
        long M = stol(st.nextToken());
        
        if (N * M == 2) sb.append("ChongChong");
        else sb.append("GomGom");
        
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}