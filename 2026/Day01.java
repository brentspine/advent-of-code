import java.util.*;
import java.io.*;
import java.nio.file.*;

public class Day01 {

    private static final class ID {
        int id;
        int amount;
        public ID(int id) {
            this.id = id;
        }
    }
    public static void main(String[] args) throws Exception {
        List<String> lines = Files.readAllLines(Path.of("2026/day01.txt"));

        ID[] ids = new ID[1001];
        for(String c : lines) {
            c = c.strip();
            int num = Integer.parseInt(c);
            if(ids[num] == null) ids[num] = new ID(num);
            ids[num].amount++;
        }

        // Life is short, use n log n (actually its O(1) because 1001 is constant :P)
        Arrays.sort(ids, (a,b) -> {
            if(a == null && b == null) return 0; // https://stackoverflow.com/a/19041290/16805423
            if(a == null) return -1;
            if(b == null) return 1;
            //return Integer.compare(a.amount, b.amount);
            return Integer.compare(b.amount, a.amount);
            // Swap comparisons for part 1 vs part 2
        });

        System.out.println(ids[1000].id * ids[999].id * ids[998].id);
    }
}
