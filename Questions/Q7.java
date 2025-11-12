package Questions;
//Brace your keyboard
//inzva community built algoleague for every algorithm enthusiast hungry for self-improvement and friendly competition. Have fun and good luck!

import java.util.*;
import java.io.*;

class Main {
    public static void main (String[] args) {
        FastReader fr = new FastReader();
        int n = fr.nextInt();
        String str = fr.nextLine();
        String compressed = compress(str);
        while(str.equals(compressed) == false){
            str = compressed;
            compressed = compress(compressed);
        }
        System.out.println(compressed);
    }
    private static String compress(String str){
        
        StringBuilder compressed = new StringBuilder();
        char countingChar = str.charAt(0);
        int tempCount = 1;
        if(str.length()<2) return countingChar + "";
        for(int i = 1; i<str.length(); i++){
            char cur = str.charAt(i);
            
            if(cur == countingChar){
                tempCount++;
            }
            
            else{
                compressed.append(countingChar);
                if(tempCount!=1)
                    compressed.append(tempCount + "");
                countingChar = cur;
                tempCount = 1;
            }
        }
        compressed.append(countingChar);
        if(tempCount!=1)
            compressed.append(tempCount + "");
        String res = compressed.toString();
        return res;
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
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }
        
        int nextInt() { return Integer.parseInt(next()); }
        long nextLong() { return Long.parseLong(next()); }
        double nextDouble() { return Double.parseDouble(next()); }
        String nextLine() {
            String str = "";
            try {
                str = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return str;
        }
    }
}

