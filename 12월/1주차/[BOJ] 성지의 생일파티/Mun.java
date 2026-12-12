import java.io.*;
import java.util.*;

public class Mun {
	public static void main(String[] args) throws IOException {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    int N = Integer.parseInt(br.readLine());
	    int[] ks = new int[N];
	    for(int i=0;i<N;i++) {
	        ks[i] = Integer.parseInt(br.readLine());
	    }
	    Arrays.sort(ks);
	    for(int i=0;i<N;i++) {
	        if(ks[i] <= i) {
	            System.out.print(i+1);
	            break;
	        }
	    }
	}
}
