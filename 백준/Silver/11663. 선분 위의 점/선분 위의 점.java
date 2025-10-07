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

        int[] dots = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            dots[i] = stoi(st.nextToken());
        }
        Arrays.sort(dots);

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int l_left = stoi(st.nextToken());
            int l_right = stoi(st.nextToken());
            int d_left = -1;
            int d_right = -1;

            int left = 0;
            int right = N - 1;
            while (left <= right) {
                int mid = (left + right) / 2;
                if (dots[mid] > l_right) {
                    right = mid - 1;
                } else {
                    d_right = mid;
                    left = mid + 1;
                }
            }

            left = 0;
            right = N - 1;
            while (left <= right) {
                int mid = (left + right) / 2;
                if (dots[mid] < l_left) {
                    left = mid + 1;
                } else {
                    d_left = mid;
                    right = mid - 1;
                }
            }

            if (d_left == -1 || d_right == -1) {
                sb.append(0).append("\n");
            } else {
                sb.append(d_right - d_left + 1).append("\n");
            }
        }


        sb.setLength(sb.length() - 1);

        bw.write(sb.toString());

        bw.flush();
        bw.close();
        br.close();
    }
}