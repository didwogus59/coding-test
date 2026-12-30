import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;
public class Main {
    //    static int[] arr;
//    static int[][] sum;
    static int n;
    static int k;
    static long ans = 0L;
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] fire = new int[n];
        int[] st = new int[m];

        for(int i = 0; i < n; i++) {
            fire[i] = sc.nextInt();
        }
        for(int i = 0; i < m; i++) {
            st[i] = sc.nextInt();
        }

        Arrays.sort(fire);
        Arrays.sort(st);
        int[] min = new int[n];
        int s = 0;
        int now = 0;

        while(s < m && now < n) {
            if(st[s] < fire[now]) {
                s++;
            }
            else {
                int dis = st[s] - fire[now];

                if(s > 0) {
                    dis = Math.min(dis, Math.abs(st[s-1]-fire[now]));
                }
                if(min[now] != 0)
                   min[now] = Math.max(min[now], dis);
                else
                    min[now] = dis;
                now++;
            }
        }
        while(now < n) {
            if(min[now] != 0)
                min[now] = Math.min(Math.abs(fire[now]-st[s-1]), min[now]);
            else
                min[now] = Math.abs(fire[now]-st[s-1]);
            now++;
        }
        while(s < m) {
            if(min[now - 1] != 0)
                min[now - 1] = Math.min(Math.abs(fire[now - 1]-st[s]),min[now - 1]);
            else
                min[now - 1] = Math.abs(fire[now - 1]-st[s]);
            s++;
        }
        for(int i = 0; i < n; i++) {
            ans = Math.max(ans, min[i]);
        }
        System.out.println(ans);
    }


    static class pair implements Comparable<pair>{
        int x;
        int y;
        int z = 0;
        int idx;
        public pair(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public pair(int x, int y, int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
        @Override
        public int compareTo(pair b) {
            if(this.x == b.x) {
                return  b.y - this.y;
            }
            return this.x - b.x;
        }
    }
    static class node implements Comparable<node>{
        node pre = null;
        node nxt = null;
        public int val;
        public String str;
        public node(int v) {
            this.val = v;
        }
        public node(String str) {this.str = str;}

        @Override
        public int compareTo(node b) {
            return this.val - b.val;
        }
    }

}



