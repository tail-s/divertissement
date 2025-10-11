import java.io.*;
import java.util.*;

/**
 *  10^9 * 10^5 << long
 *  MAX_VALUE로 설정하는 것은 오버플로우 위험
 */
class Main {
    public static int stoi(String str) { return Integer.parseInt(str); }

    public static StringBuilder sb = new StringBuilder();;
    public static StringTokenizer st;
    public static long ans = 0;
    public static int[] arr;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        st = new StringTokenizer(br.readLine());
        int N = stoi(st.nextToken());
        int M = stoi(st.nextToken());
        arr = new int[N];
        long max = 0;
        for (int i = 0; i < N; i++) {
            arr[i] = stoi(br.readLine());
            max = Math.max(max, arr[i]);
        }

        long left = 1;
        long right = max * 1000000000L;
        while (left <= right) {
            long mid = (left + right) / 2;
            long cnt = 0;
            for (int i = 0; i < N; i++) {
                cnt += mid / arr[i];    // i번 심사대에서 mid초 동안 심사할 수 있는 사람 수
                if (cnt >= M) break;    // M을 넘는다면 더 이상 계산할 필요가 없음
            }

            if (cnt >= M) {
                ans = mid;
                right = mid - 1;    // 시간을 더 줄여도 가능한지 볼까?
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