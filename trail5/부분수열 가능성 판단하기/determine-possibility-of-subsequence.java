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
        int[] arr = new int[n];
        int[] sub = new int[m];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for(int j = 0; j < m; j++) {
            sub[j] = sc.nextInt();
        }
        int[] left = new int[n];
        int[] right = new int[n];

        int now = 0;
        if(arr[0] == sub[0]) {
            left[0] = 1;
            now = 1;
        }
        for(int i = 1; i < n; i++) {
            left[i] = left[i-1];
            if(now == m)
                break;
            if(arr[i] == sub[now]) {
                left[i] += 1;
                now++;
            }
        }
        now = m - 1;
        if(arr[n-1] == sub[m-1]) {
            right[n - 1] = 1;
            now = m - 2;
        }
        for(int i = n - 2; i >= 0; i--) {
            right[i] = right[i + 1];
            if(now == -1) {
                break;
            }
            if(arr[i] == sub[now]) {
                right[i] += 1;
                now--;
            }
        }
        int[] idx = new int[m + 1];
        for(int i = 0; i < n - 1; i++) {
            if(left[i] + right[i + 1] >= m - 1) {
                idx[left[i]] = 1;
            }
        }
        ans = 0;
        if(left[n-1] >= m - 1)
            idx[m-1] = 1;
        if(right[0] >= m - 1)
            idx[0] = 1;
        for(int i = 0; i <= m; i++) {
            ans += idx[i];
        }

        if(m == 1)
            ans = 1;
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



