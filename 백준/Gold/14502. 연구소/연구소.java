import java.util.*;
import java.io.*;

public class Main {

    static int[] dy = new int[] {-1, 0, 1, 0};
    static int[] dx = new int[] {0, -1, 0, 1};

    static int[][] map;
    static int n,m;
    
    static int maxArea = Integer.MIN_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        map = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            for (int j = 0; j < m; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        setWall(0);
        System.out.println(maxArea);


    }

    public static void setWall(int count) {
        if (count == 3) {
            maxArea = Integer.max(maxArea, simulate());
            return;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (map[i][j] == 0) {
                    map[i][j] = 1;
                    setWall(count+1);
                    map[i][j] = 0;
                }
            }
        }
    }

    public static int simulate() {
        int[][] copiedMap = new int[n][m];
        for (int i = 0; i < n; i++) {
            copiedMap[i] = map[i].clone();
        }

        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (copiedMap[i][j] == 2) {
                    visited[i][j] = true;
                    queue.add(new int[] {i, j});

                    while(!queue.isEmpty()) {
                        int[] curr = queue.poll();
                        for (int k = 0; k < 4; k++) {
                            int ny = curr[0] + dy[k];
                            int nx = curr[1] + dx[k];

                            if (ny >= 0 && ny < n && nx >= 0 && nx < m && !visited[ny][nx] && copiedMap[ny][nx] == 0) {
                                copiedMap[ny][nx] = 2;
                                visited[ny][nx] = true;
                                queue.add(new int[] {ny,nx});
                            }
                        }
                    }
                }
            }
        }

        int count = 0;
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if (copiedMap[i][j] == 0) {
                    count++;
                }
            }
        }

        return count;
        

    }


}