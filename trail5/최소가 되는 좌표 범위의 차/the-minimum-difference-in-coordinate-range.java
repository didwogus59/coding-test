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
        pair[] arr =new pair[n];
        for(int i = 0; i < n; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            arr[i] = new pair(x, y);
        }
        Arrays.sort(arr);
        int fst = 0;
        int lst = 1;
        ans = -1;
        if(n > 1) {
            int dis = Math.abs(arr[0].y - arr[1].y);

            PriorityQueue<pair> max = new PriorityQueue<>(Collections.reverseOrder());
            PriorityQueue<pair> min = new PriorityQueue<>();
            max.add(new pair(arr[0].y, 0));
            max.add(new pair(arr[1].y, 1));
            min.add(new pair(arr[0].y, 0));
            min.add(new pair(arr[1].y, 1));
            if (dis >= d)
                ans = arr[1].x - arr[0].x;

            while (fst < n) {
                if (dis < d) {
                    lst++;
                    if (lst < n) {
                        max.add(new pair(arr[lst].y, lst));
                        min.add(new pair(arr[lst].y, lst));
                    } else {
                        break;
                    }
                } else {
                    if (ans != -1)
                        ans = Math.min(ans, arr[lst].x - arr[fst].x);
                    else
                        ans = arr[lst].x - arr[fst].x;
                    fst++;
                }
                if (!min.isEmpty() && !max.isEmpty()) {
                    while (max.peek().y < fst) {
                        max.poll();
                        if (max.isEmpty()) {
                            dis = d;
                            break;
                        }
                    }
                    while (min.peek().y < fst) {
                        min.poll();
                        if (min.isEmpty()) {
                            dis = d;
                            break;
                        }
                    }
                    if (!min.isEmpty() && !max.isEmpty()) {
                        dis = max.peek().x - min.peek().x;
//                    System.out.println(dis);
                    }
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



