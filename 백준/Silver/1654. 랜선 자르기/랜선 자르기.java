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

//        sb = new StringBuilder();
        st = new StringTokenizer(br.readLine());

        int K = stoi(st.nextToken());
        int N = stoi(st.nextToken());
        int[] arr = new int[K];

        int max = 0;
        for (int i = 0; i < K; i++) {
            arr[i] = stoi(br.readLine());
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        long left = 1;
        long right = max;
        long ans = 0;
        while (left <= right) {
            long mid = (left + right) / 2;
            long cnt = 0;

            for (int i = 0; i < K; i++) {
                cnt += arr[i] / mid;
            }

            if (cnt >= N) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        bw.write(ans + "");

        bw.flush();
        bw.close();
        br.close();
    }
}