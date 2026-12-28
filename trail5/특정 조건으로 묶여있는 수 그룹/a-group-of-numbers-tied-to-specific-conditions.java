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
        int d = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);
        ans = 1;
        int[] right = new int[n + 1];
        int fst = n - 1;
        int lst = n - 1;
        while(lst >= 0) {
            if(arr[lst] - arr[fst] <= d) {
                right[fst] = lst - fst + 1;
                fst--;
            }
            else {
                lst--;
            }
            if(fst < 0)
                break;
        }
        int[] left = new int[n + 1];

        fst = 0;
        lst = 0;
        while(fst < n) {
            if(arr[lst] - arr[fst] <= d) {
                left[lst] = lst - fst + 1;
                lst++;
            }
            else {
                fst++;
            }
            if(lst == n)
                break;
        }
        int[] maxL = new int[n + 1];
        int[] maxR = new int[n + 1];
        maxL[0] = left[0];
        for(int i = 1; i < n; i++) {
            maxL[i] = Math.max(maxL[i-1], left[i]);
        }
        maxR[n-1] = right[n-1];
        for(int i = n - 2; i >= 0; i--) {
            maxR[i] = Math.max(maxR[i+1], right[i]);
        }
        for(int i = 0; i < n - 1; i++) {
            ans = Math.max(maxL[i] + maxR[i + 1], ans);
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



