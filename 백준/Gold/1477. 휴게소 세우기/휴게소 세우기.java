import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int l = Integer.parseInt(st.nextToken());

        int[] pos = new int[n + 2];

        pos[0] = 0;
        pos[n + 1] = l;

        if (n > 0) {
            st = new StringTokenizer(br.readLine());
            for (int i = 1; i <= n; i++) {
                pos[i] = Integer.parseInt(st.nextToken());
            }
        }

        Arrays.sort(pos);

        int start = 1;
        int end = l;

        while (start < end) {
            int mid = (start + end) / 2;

            int cnt = 0;

            for (int i = 1; i < n + 2; i++) {
                cnt += (pos[i] - pos[i - 1] - 1) / mid;
            }

            if (cnt > m) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }

        System.out.println(start);
    }
}