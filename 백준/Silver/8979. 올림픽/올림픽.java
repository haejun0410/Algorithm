import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[][] medals = new int[n + 1][3];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            int idx = Integer.parseInt(st.nextToken());

            medals[idx][0] = Integer.parseInt(st.nextToken());
            medals[idx][1] = Integer.parseInt(st.nextToken());
            medals[idx][2] = Integer.parseInt(st.nextToken());
        }

        int rank = 1;

        for (int i = 1; i <= n; i++) {
            // 금메달이 많은 경우
            if (medals[i][0] > medals[k][0]) {
                rank++;
            }
            // 금메달이 같은 경우
            else if (medals[i][0] == medals[k][0]) {
                // 은메달이 많은 경우
                if (medals[i][1] > medals[k][1]) {
                    rank++;
                }
                // 은메달까지 같고 동메달이 많은 경우
                else if (medals[i][1] == medals[k][1]
                        && medals[i][2] > medals[k][2]) {
                    rank++;
                }
            }
        }

        System.out.println(rank);
    }
}