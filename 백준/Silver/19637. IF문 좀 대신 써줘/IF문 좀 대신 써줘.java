import java.io.*;
import java.util.*;

/**
 *  비 내림차순으로 주어짐 -> 정렬 불필요
 */
class Main {
    public static int stoi(String str) { return Integer.parseInt(str); }

    public static StringBuilder sb;
    public static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        sb = new StringBuilder();
        st = new StringTokenizer(br.readLine());

        int N = stoi(st.nextToken());
        int M = stoi(st.nextToken());

        String[] titles = new String[N];
        int[] scores = new int[N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            titles[i] = st.nextToken();
            scores[i] = stoi(st.nextToken());
        }

        for (int i = 0; i < M; i++) {
            int target =  stoi(br.readLine());
            int left = 0;
            int right = N - 1;
            String ans = "";
            while (left <= right) {
                int mid = (left + right) / 2;
                if (scores[mid] >= target) {
                    ans = titles[mid];
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            sb.append(ans).append("\n");
        }

        sb.setLength(sb.length() - 1);

        bw.write(sb.toString());

        bw.flush();
        bw.close();
        br.close();
    }
}