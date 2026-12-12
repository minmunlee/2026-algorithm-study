import java.io.*;
import java.util.*;

public class Mun {
	public static void main(String[] args) throws IOException {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    int N = Integer.parseInt(br.readLine());
	    StringTokenizer st = new StringTokenizer(br.readLine());
        long min = Long.parseLong(st.nextToken());
        long max = 0;
        for (int i=1;i<N;i++) {
            long p = Long.parseLong(st.nextToken());
            max = Math.max(max, p - min);
            min = Math.min(min, p);
        }
        System.out.println(max);
	}
}
