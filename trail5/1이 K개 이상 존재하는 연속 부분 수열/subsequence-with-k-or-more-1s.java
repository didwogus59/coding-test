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

        int cnt = 0;
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if(arr[i] == 1)
                cnt++;
        }

        int fst = 0;
        int end = 0;
        if(cnt >= m)
            ans = n;
        else
            ans = -1;
        cnt = 0;
        if(arr[0] == 1)
            cnt = 1;
        while(fst < n) {
            if(cnt >= m) {
                ans = Math.min(ans, end - fst + 1);
                if(arr[fst] == 1) {
                    cnt--;
                }
                fst++;
            }
            else {
                end++;
                if(end == n)
                    break;
                if(arr[end] == 1) {
                    cnt++;
                }
            }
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



