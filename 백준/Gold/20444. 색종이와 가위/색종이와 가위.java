import java.io.*;
import java.util.*;

/**
 * 이분탐색 스케일로 줄이는 대상 -> 가위질
 * 색종이를 가위로 자를 때마다 +2, +2, +3, +3, +4, +4... 순으로 증가 -> 너무 막막한데
 * 조각 수 = 가로 조각 수 * 세로 조각 수
 * 가로 x회, 세로 n - x회 자를 때 (x + 1) * (n - x + 1)
 * n번의 가위질로 k개의 색종이 조각으로 만들 수 있는지
 * x와 n - x의 비율을 조절해가며 찾는 문제구나?
 * 이분탐색 스케일로 줄이는 대상 -> "특정 방향의" 가위질 ex) x
 */
class Main {
    public static int stoi(String str) { return Integer.parseInt(str); }
    public static long stol(String str) { return Long.parseLong(str); }

    public static StringBuilder sb = new StringBuilder();
    public static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        st = new StringTokenizer(br.readLine());
        long n = stol(st.nextToken());
        long k = stol(st.nextToken());

        boolean flag = false;
        long left = 0L;
        long right = n;
        while (left <= right) {
            long mid = (left + right) / 2;
            long sum = (mid + 1) * (n - mid + 1);
            
            if (sum == k) {
                flag = true;
                break;
            } else if (sum > k) {
                left = mid + 1;
            } else right = mid - 1;
        }

        sb.append(flag ? "YES" : "NO");
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}