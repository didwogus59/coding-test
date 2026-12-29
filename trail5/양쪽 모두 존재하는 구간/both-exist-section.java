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
        int[] in = new int[d + 1];
        int[] out = new int[d + 1];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            out[arr[i]]++;
        }

        int fst = 0;
        int lst = 0;
        int cntI = 0;
        int cntO = d;
        ans = n;
        int tmp = arr[lst];
        if(arr[lst] <= d) {
            in[tmp]++;
            out[tmp]--;
            if(out[tmp] == 0)
                cntO--;
            if(in[tmp] == 1)
                cntI++;
        }


        while(fst < n) {
            if(cntI == d) {
                if(cntO == d) {
                    ans = Math.min(ans, lst - fst + 1);
                }
                tmp = arr[fst];
                if(tmp <= d) {
                    in[tmp]--;
                    out[tmp]++;

                    if(in[tmp] == 0)
                        cntI--;
                    if(out[tmp] == 1)
                        cntO++;
                }
                fst++;
                if(fst == n)
                    break;
            }
            else {
                lst++;
                if(lst == n)
                    break;
                tmp = arr[lst];
                if(tmp <= d) {
                    in[tmp]++;
                    out[tmp]--;

                    if(in[tmp] == 1)
                        cntI++;
                    if(out[tmp] == 0)
                        cntO--;
                }
            }
        }
        if(ans == n)
            ans = -1;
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



