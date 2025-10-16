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
        int N = stoi(st.nextToken());
        int M = stoi(st.nextToken());
        
        long xorSum = 0L;
        
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            long rowSum = 0L;
            for (int j = 0; j < M; j++) {
                long x =  stol(st.nextToken());
                rowSum += x;
            }
            xorSum ^= rowSum;
        }
        
        if (xorSum != 0) {
            sb.append("august14");
        } else sb.append("ainta");
        

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}