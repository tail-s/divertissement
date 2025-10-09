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

        int N = stoi(br.readLine());
        int[] arr = new int[N];

        st = new StringTokenizer(br.readLine());
        int max = 0;
        for (int i = 0; i < N; i++) {
            arr[i] = stoi(st.nextToken());
            max = Math.max(max, arr[i]);
        }

        int M = stoi(br.readLine());

        int left = 0;
        int right = max;
        int ans = 0;
        while (left <= right) {
            int mid = (left + right) / 2;
            int cnt = 0;
            for (int i = 0; i < N; i++) {
                cnt += Math.min(arr[i], mid);
            }

            if (cnt <= M) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        sb.append(ans);

        bw.write(sb.toString());

        bw.flush();
        bw.close();
        br.close();
    }
}