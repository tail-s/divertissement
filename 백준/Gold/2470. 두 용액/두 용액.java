import java.io.*;
import java.util.*;

/**
 *
 */
class Main {
    public static int stoi(String str) { return Integer.parseInt(str); }

    public static StringBuilder sb = new StringBuilder();
    public static StringTokenizer st;
    public static long ans = Integer.MAX_VALUE;
    public static int[] arr;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int N = stoi(br.readLine());
        st = new StringTokenizer(br.readLine());
        arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = stoi(st.nextToken());
        }
        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;
        int l_val = arr[left];
        int r_val = arr[right];
        while (left < right) {  // 서로 다른 용액을 사용해야 함
            int val = arr[left] + arr[right];
            if (Math.abs(ans) > Math.abs(val)) {
                ans = val;
                l_val = arr[left];
                r_val = arr[right];
            }

            if (val < 0) {
                left++;
            } else {
                right--;
            }
        }

        sb.append(l_val).append(" ").append(r_val);
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}