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
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++) {
            map.put(arr[i], i);
        }
        int[] memo = new int[n + 1];
        int fst = 0;
        int lst = 0;
        ans = 1;
        memo[map.get(arr[lst])]++;

        while(fst < n) {
            if(memo[map.get(arr[lst])] <= d) {
                ans = Math.max(ans, lst - fst + 1);
                lst++;
                if(lst == n)
                    break;
                memo[map.get(arr[lst])]++;
            }
            else {
                while(memo[map.get(arr[lst])] > d) {
                    memo[map.get(arr[fst])]--;
                    fst++;
                    if(fst == n)
                        break;
                }
                if(fst == n)
                    break;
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



