import java.io.*;
import java.util.*;

/**
 *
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

        int[] arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = stoi(st.nextToken());
        }

        int left = 1;
        int right = 2000000000;
        int ans = 0;
        while (left <= right) {
            long cnt = 0;
            int mid = (left + right) / 2;
            for (int i = 0; i < N; i++) {
                cnt += Math.max(arr[i] - mid, 0);
            }

            if (cnt < M) {
                right = mid - 1;
            } else {
                left = mid + 1;
                ans = mid;
            }
        }

        sb.append(ans);

        bw.write(sb.toString());

        bw.flush();
        bw.close();
        br.close();
    }
}