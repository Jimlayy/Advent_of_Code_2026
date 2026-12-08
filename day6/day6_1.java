import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;

public class day6_1 {
    public static void main(String[] args) {
        Input input = new Input("github/Advent_of_Code_2026/day6/day6.txt");
        Dictionary<String, HashSet<String>> dict = new Hashtable<String, HashSet<String>>();
        for (String line : input.lines) {
            String key = "";
            String connected = "";
            HashSet<String> connected_set = new HashSet<String>();
            for (int i = 0; i < line.length(); i++) {
                if (line.charAt(i) == '-') {
                    break;
                } else {
                    key += line.charAt(i);
                }
            }
            for (int i = key.length() + 1; i < line.length(); i++) {
                if (i == line.length() - 1) {
                    connected += line.charAt(i);
                    connected_set.add(connected);
                    connected = "";
                } else if (line.charAt(i) == ',') {
                    connected_set.add(connected);
                    connected = "";
                    continue;
                } else {
                    connected += line.charAt(i);
                }
            }
            if (dict.get(key) == null) {
                dict.put(key, connected_set);
            } else {
                dict.get(key).addAll(connected_set);
            }
            for (String connected_key : connected_set) {
                if (dict.get(connected_key) == null) {
                    HashSet<String> newSet = new HashSet<>();
                    newSet.add(key); 
                    dict.put(connected_key, newSet);
                } else {
                    dict.get(connected_key).add(key);
                }
            }
            
            key = "";
        }

        while (dict.size() > 1) {
            Enumeration<String> keys = dict.keys();
            ArrayList<String> outer_keys = new ArrayList<>();
            while (keys.hasMoreElements()) {
                String key = keys.nextElement();
                if (dict.get(key).size() < 4) {
                    outer_keys.add(key);
                }
            }
            for (String key : outer_keys) {
                HashSet<String> connections_set = dict.get(key);
                for (String connection : connections_set) {
                    dict.get(connection).remove(key);
                }
                dict.remove(key);
            }
        }

        System.out.println(dict.toString());
    }
}