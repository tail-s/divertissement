import java.io.*;
import java.util.*;

/**
 *  안전 지역이 서로 겹칠 수 있음
 */
class Main {
    public static int stoi(String str) { return Integer.parseInt(str); }

    public static StringBuilder sb = new StringBuilder();
    public static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int T = stoi(br.readLine());
        while (T-- > 0) {
            st = new StringTokenizer(br.readLine());
            int N = stoi(st.nextToken());
            int M = stoi(st.nextToken());
            int K = stoi(st.nextToken());
            
            if (Math.max(N, M) < K * 2) {
                sb.append("Yuto").append("\n");
            } else {
                if ((N * M) % 2 == 0) sb.append("Platina").append("\n");
                else sb.append("Yuto").append("\n");
            }
        }

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}