import java.util.*;
import java.io.*;
import java.nio.file.*;

public class Day02 {

    public static void main(String[] args) throws Exception {
        // Just sort and run part1 again
        // Or easier: Accumulate amount each char and then calculate in O(1)
        // Each step is 6 steps except between switches, where it is the normal stepping behavior

        List<String> lines = Files.readAllLines(Path.of("2026/day02.txt"));
        String input = lines.get(0).strip();

        int[] freq = new int[26];
        for(char c : input.toCharArray()) {
            freq[c-'a']++;
        }
        int steps = 0;
        int last = 0;
        // O(1) :D
        for(int i = 0; i < "roygbv".length(); i++) {
            int f = freq["roygbv".charAt(i)-'a'];
            if(f == 0) continue;
            steps -= i-last;
            steps += f*6;
            last = i;
        }
        System.out.println(steps);
    }

    public static void part1() throws IOException {
        List<String> lines = Files.readAllLines(Path.of("2026/day02.txt"));
        String input = lines.get(0).strip();

        // roygbv (6 colors)
        // Each step is gonna be at most 6 and at least 1
        int[] pattern = new int[26];
        for(int i = 1; i <= "roygbv".length(); i++) {
            pattern["roygbv".charAt(i-1)-'a'] = i;
        }

        int pos = 1; // = pattern['r'-'a'];
        int steps = 0;
        for(char c : input.toCharArray()) {
            int newPos = pattern[c-'a'];
            if(pos >= newPos) {
                pos -= 6; // Simulate repeating pattern :3
            }
            steps += newPos - pos;
            pos = newPos;
        }
        System.out.println(steps);
    }
}
