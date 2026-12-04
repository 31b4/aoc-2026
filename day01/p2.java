package day01;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Dictionary;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class p2 {
    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new FileReader("input.txt"));
        ArrayList<Integer> everything = new ArrayList<Integer>();

        try {
            String line = br.readLine();

            while (line != null) {
                everything.add(Integer.parseInt(line));
                line = br.readLine();
            }
        } finally {
            br.close();
        }
        System.out.println(everything);
        
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();;

        for(Integer i: everything){
            if(!map.containsKey(i)){
                map.put(i, 1);
            } else {
                map.put(i, map.get(i) + 1);
            }
        }
        System.out.println(map);
        List<Integer> keys = map.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue()).limit(3).map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println(keys);
        int sum = 1;
        for(Integer i: keys){
            sum *= i;
        }
        System.out.println(sum);
    }
    
}