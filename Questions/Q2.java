package Questions;

//Brace your keyboard
//inzva community built algoleague for every algorithm enthusiast hungry for self-improvement and friendly competition. Have fun and good luck!

import java.util.*;
import java.io.*;

class Main {
    public static void main (String[] args) {
        int count = 0;
        FastReader fr = new FastReader();
        int sayi = fr.nextInt();
        String sonuc = sayi%2==0 ? "Ayla " : "Boran ";
        while(sayi != 0) {
            if(sayi%4 == 0 || sayi % 2 == 1) {
                sayi = sayi -1;
                count++;
            } else if(sayi%4==2) {
                sayi = sayi / 2;
                count++;
            }
        }
        System.out.println(sonuc + count);
    }
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return st.nextToken();
        }
	String nextLine() {
		String str = "";
		try  {
			str = br.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return str;
	}
        int nextInt() { return Integer.parseInt(next());}
}
}