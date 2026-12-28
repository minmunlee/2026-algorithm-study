import java.io.*;
import java.util.*;

public class Mun {
    static int H, W;
    
	public static void main(String[] args) throws IOException {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st = new StringTokenizer(br.readLine(), " ");
	    H = Integer.parseInt(st.nextToken());
	    W = Integer.parseInt(st.nextToken());
	    int N = Integer.parseInt(br.readLine());
	    
	    int[][] stickers = new int[N][2];
	    for(int i=0;i<N;i++) {
	        st = new StringTokenizer(br.readLine(), " ");
	        int R = Integer.parseInt(st.nextToken());
	        int C = Integer.parseInt(st.nextToken());
	        stickers[i][0] = R;
	        stickers[i][1] = C;
	    }
	    
	    int ans = 0;
	    for(int i=0;i<N;i++) {
	        for(int j=i+1;j<N;j++) {
	            int r1 = stickers[i][0];
	            int c1 = stickers[i][1];
	            int r2 = stickers[j][0];
	            int c2 = stickers[j][1];
	            int area = r1 * c1 + r2 * c2;
	            if(area <= ans) {
	                continue;
	            }
	            if(can(r1, c1, r2, c2) || can(r1, c1, c2, r2)
	            || can(c1, r1, r2, c2) || can(c1, r1, c2, r2)) {
	                ans = area;
	            }
	        }
	    }
	    System.out.print(ans);
	}
	
	private static boolean can(int r1, int c1, int r2, int c2) {
	    return (r1 + r2 <= H && Math.max(c1, c2) <= W) 
	    || (Math.max(r1, r2) <= H && c1 + c2 <= W);
	}
}
