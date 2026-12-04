package DSa.AdventOfCode;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AdventOfCodeDay4 {
    public static void main() throws IOException {
        File file = new File("C:\\Users\\5221fj\\IdeaProjects\\dsa\\src\\DSa\\input.txt");
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));

        // part two
        String line;
        StringBuilder longLine = new StringBuilder();
        while (true) {
            line = bufferedReader.readLine();
            if (line == null)
                break;
            longLine.append(line);
        }



        int res = 0;
//        while (true) {
//            line = bufferedReader.readLine();
            line = longLine.toString();
//            if (line == null)
//                break;

            char[] chars = line.toCharArray();


            for (int length = 1; length <= chars.length; length++) {
                // probably do a binary search or something but brute force just works in advent of code so :((
                char[] allocatedChar = new char[chars.length];
                boolean found = true;
                if (length >= 0) System.arraycopy(chars, 0, allocatedChar, 0, length);
                for (int start = length; start < chars.length; start += length) {
                    for (int i = start; i < (start + length) && i < chars.length; i++) {
                        if (chars[i] == '?')
                            continue;
                        if (allocatedChar[i-start] == '?')
                            allocatedChar[i-start] = chars[i];
                        if (chars[i] != allocatedChar[i-start]) {
                            found = false;
                            break;
                        }
                    }
                    if (!found)
                        break;
                }
                if (found) {
                    res += length;
                    break;
                }
            }
            line = null;
//            System.out.println(res);
//        }

        System.out.println(res);

    }
}
