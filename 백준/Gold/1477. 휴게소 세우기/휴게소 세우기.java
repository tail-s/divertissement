import java.util.Arrays;
import java.util.Scanner;

/**
 * 매개변수탐색문제 - 휴게소를 추가한 후 없는 구간의 길이를 비교하지 않고,
 * 휴게소가 없는 구간의 길이를 fix한 후, 해당 길이일 때 휴게소가 몇 개 지어질 수 있는지 탐색
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();
        int L = sc.nextInt();
        int[] arr = new int[N + 2];
        arr[0] = 0;
        arr[N + 1] = L;
        for (int i = 1; i <= N; i++) arr[i] = sc.nextInt();
        Arrays.sort(arr);
        sc.close();

        int left = 1;
        int right = L - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int cnt = 0;

            for (int i = 0; i < arr.length - 1; i++) {
                cnt += (arr[i + 1] - arr[i] - 1) / mid;
            }

            if (cnt <= M) {
                right = mid - 1;
            } else left = mid + 1;
        }

        System.out.println(left);

    }

}