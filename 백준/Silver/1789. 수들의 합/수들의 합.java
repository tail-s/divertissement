import java.io.*;

/**
 *  자연수 N의 최댓값은 곧 1부터 mid까지의 합이 됨.
 *  mid를 이분탐색으로 특정하는 풀이로 접근.
 */
class Main {
    public static int stoi(String str) { return Integer.parseInt(str); }
    public static long stol(String str) { return Long.parseLong(str); }

    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        long S = stol(br.readLine());
        long ans = 0;

        long left = 0;
        long right = 4294967295L;
        while (left <= right) {
            long mid = (left + right) / 2;
            if (mid * (mid + 1) / 2 > S) {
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