import java.io.*;
import java.util.*;

/**
 *  1,000,000 * 5,000
 */
class Main {
    public static int stoi(String str) { return Integer.parseInt(str); }

    public static StringBuilder sb = new StringBuilder();;
    public static StringTokenizer st;
    public static long ans = 0;
    public static int[] arr;

    public static boolean canCross(long K) {
        boolean[] visited = new boolean[arr.length];
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(0);
        visited[0] = true;

        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int i = cur + 1; i < arr.length; i++) {
                long cost = (long) (i - cur) * (1 + Math.abs(arr[i] - arr[cur]));
                if (cost > K || visited[i]) continue;
                if (i == arr.length - 1) {
                    return true;
                }
                visited[i] = true;
                q.offer(i);
            }
        }
        return false;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int N = stoi(br.readLine());
        arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = stoi(st.nextToken());
        }

        long left = 0;
        long right = 5000000000L;
        while (left <= right) {
            long mid = (left + right) / 2;

            if (canCross(mid)) {
                ans = mid;
                right = mid - 1;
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