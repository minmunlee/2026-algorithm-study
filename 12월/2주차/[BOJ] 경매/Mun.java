import java.io.*;
import java.util.*;

public class Mun {
	public static void main(String[] args) throws IOException {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    String[] UN = br.readLine().split(" ");
	    int U = Integer.parseInt(UN[0]);
	    int N = Integer.parseInt(UN[1]);
	    int[] count = new int[U+1];
	    HashMap<Integer, String> map = new HashMap<>();
	    for(int i=0;i<N;i++) {
	        String[] SP = br.readLine().split(" ");
	        String S = SP[0];
	        int P = Integer.parseInt(SP[1]);
	        map.putIfAbsent(P, S);
	        count[P]++;
	    }
	    int min = N+1;
	    int minP = 0;
	    for(int i=1;i<=U;i++) {
	        if(count[i] != 0 && count[i] < min) {
	            min = count[i];
	            minP = i;
	        }
	    }
	    System.out.print(map.get(minP) + " " + minP);
	}
}
