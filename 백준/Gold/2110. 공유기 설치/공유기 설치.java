import java.util.*;
import java.io.*;

class Main {

    public static int stoi(String str) { return Integer.parseInt(str); }
    public static StringBuilder sb = new StringBuilder();
    public static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        st = new StringTokenizer(br.readLine());
        int N = stoi(st.nextToken());
        int C = stoi(st.nextToken());
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = stoi(br.readLine());
        }
        Arrays.sort(arr);

        int left = 1;
        int right = arr[N - 1] - arr[0];
        int ans = 0;
        while (left <= right) {
            int mid = (left + right) / 2;
            int cnt = 1;
            int last = arr[0];

            for (int i = 0; i < N; i++) {
                if (arr[i] - last >= mid) {
                    cnt++;
                    last = arr[i];
                }
            }

            if (cnt >= C) {
                ans = mid;
                left = mid + 1;
            } else right = mid - 1;
        }

        bw.write(ans + "");
        
        bw.flush();
        bw.close();
        br.close();
    }
}
