import java.util.Dictionary;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;

public class day6_2 {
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

        String start = "";
        Enumeration<String> keys = dict.keys();
        while (keys.hasMoreElements()) {
            String key = keys.nextElement();
            if (dict.get(key).size() == 2) {
                start = key;
                break;
            }
        }
        double square_size = Math.sqrt(dict.size());
        String[][] grid = new String[(int)square_size][(int)square_size];
        String curr = start;
        String prev = "";
        String next_num_after_turn = "";
        boolean found_corner = false;
        boolean found_corner_delay = false;
        Dictionary<String, int[]> pos_dict = new Hashtable<String, int[]>();
        for (int i = 0; i < (int)square_size; i++) {
            for (int j = 0; j < (int)square_size; j++) {
                int[] pos = new int[2];
                if (i % 2 == 0) {
                    grid[i][j] = curr;
                    pos[0] = i;
                    pos[1] = j;
                    pos_dict.put(curr, pos);
                } else {
                    grid[i][(int)square_size - 1 - j] = curr;
                    pos[0] = i;
                    pos[1] = (int)square_size - 1 - j;
                    pos_dict.put(curr, pos);
                }
                if (i == (int)square_size - 1 && j == (int)square_size - 1) {
                    break;
                }
                if (found_corner_delay) {
                    for (String connected : dict.get(curr)) {
                        if (connected.equals(next_num_after_turn)) {
                            prev = curr;
                            curr = connected;
                        }
                    }
                    found_corner_delay = false;
                    continue;
                }
                if (found_corner) {
                    found_corner_delay = true;
                    found_corner = false;
                }
                for (String connected : dict.get(curr)) {
                    if (dict.get(connected).size() == 2 && !connected.equals(prev)) {
                        for (String connected2 : dict.get(curr)) {
                            if (dict.get(connected2).size() == 4) {
                                next_num_after_turn = connected2;
                                break;
                            }
                        }
                        for (String connected_prev : dict.get(prev)) {
                            dict.get(connected_prev).remove(prev);
                        }
                        dict.remove(prev);
                        prev = curr;
                        curr = connected;
                        found_corner = true;
                        break;
                    }
                }
                if (found_corner) {
                    continue;
                } else {
                    for (String connected : dict.get(curr)) {
                        if (dict.get(connected).size() == 3 && !connected.equals(prev)) {
                            if (prev != "") {
                                for (String connected_prev : dict.get(prev)) {
                                    dict.get(connected_prev).remove(prev);
                                }
                                dict.remove(prev);
                            }
                            prev = curr;
                            curr = connected;
                            break;
                        }
                    }
                }
            }
        }

        for (int i = 0; i < (int)square_size; i++) {
            String line = "";
            for (int j = 0; j < (int)square_size; j++) {
                line += grid[i][j] + " ";
            }
            System.out.println(line);
        }
        
        boolean done = false;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 4; j++){
                int[] id1_pos = pos_dict.get("1");
                int[] id2_pos = pos_dict.get("2");
                int[] id3_pos = pos_dict.get("3");
                System.out.println("1: (" + id1_pos[0] + ", " + id1_pos[1] + ")");
                System.out.println("2: (" + id2_pos[0] + ", " + id2_pos[1] + ")");
                System.out.println("3: (" + id3_pos[0] + ", " + id3_pos[1] + ")");
                System.out.println("------");
                if (id1_pos[0] - id2_pos[0] == 18
                    && id3_pos[0] - id1_pos[0] == 9
                    && id3_pos[0] - id2_pos[0] == 27
                    && id2_pos[1] - id1_pos[1] == 29
                    && id3_pos[1] - id1_pos[1] == 5
                    && id2_pos[1] - id3_pos[1] == 24 
                ) {
                    done = true;
                    break;
                }
                grid = rotateCW(grid, (int)square_size, pos_dict);
            }
            if (done) {
                break;
            }
            flip(grid, pos_dict);
        }

        int[] offset = new int[2];
        offset[0] = 47 - pos_dict.get("1")[0];
        System.out.println(offset[0]);
        offset[1] = 30 - pos_dict.get("1")[1];
        System.out.println(offset[1]);
        int[] coords_2026 = new int[2];
        coords_2026[0] = pos_dict.get("2026")[0] + offset[0];
        coords_2026[1] = pos_dict.get("2026")[1] + offset[1];
        System.out.println("x: " + coords_2026[0] + " y: " + coords_2026[1]);
    }

    static String[][] rotateCW(String[][] mat, int dimension, Dictionary<String, int[]> pos_dict) {
        String[][] ret = new String[dimension][dimension];
        for (int r = 0; r < dimension; r++) {
            for (int c = 0; c < dimension; c++) {
                int[] new_pos = new int[2];
                ret[c][dimension-1-r] = mat[r][c];
                new_pos[0] = c;
                new_pos[1] = dimension-1-r;
                pos_dict.put(mat[r][c], new_pos);
            }
        }
        return ret;
    }

    static void flip(String[] array, Dictionary<String, int[]> pos_dict) {
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int temp_pos = pos_dict.get(array[left])[1];
            String temp = array[left];
            pos_dict.get(array[left])[1] = pos_dict.get(array[right])[1];
            array[left] = array[right];
            pos_dict.get(array[right])[1] = temp_pos;
            array[right] = temp;
            ++left;
            --right;
        }
    }

    static void flip(String[][] rows, Dictionary<String, int[]> pos_dict) {
        for (String[] row : rows) {
            flip(row, pos_dict);
        }
    }
}