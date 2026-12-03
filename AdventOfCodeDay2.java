package DSa.AdventOfCode;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class AdventOfCodeDay2 {
    public static void main() throws IOException {
        File file = new File("C:\\Users\\5221fj\\IdeaProjects\\dsa\\src\\DSa\\input.txt");
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));

        char[] program = bufferedReader.readLine().toCharArray();

        int[] charCount = new int[26];

        for (char c : program)
            charCount[c - 'a']++;

        char[] chars = "roygbv".toCharArray();

        int[][] distanceMap = new int[26][26];

        for (int i = 0; i < chars.length; i++) {
            int distance = 0;
            for (int j = 0; j < chars.length; j++) {
                char from = chars[i];
                char to = chars[(i + j + 1) % 6];
                distanceMap[from - 'a'][to - 'a'] = ++distance;
            }
        }

        int res = 0;

        char currPos = 'r';
        int left = 1, right = 5;
        StringBuilder optimisedProgram = new StringBuilder();

        while (true){
            int maxDist = -1;
            int charIndex = 0;
            for (int i = 0; i < 26; i++) {
                int dis = distanceMap[currPos - 'a'][i];

                if(charCount[i]>0 && dis > maxDist){
                    maxDist = dis;
                    charIndex = i;
                }
            }
            if(maxDist < 0)
                break;
            optimisedProgram.repeat(String.valueOf((char) (charIndex+'a')), charCount[charIndex]);
            charCount[charIndex]=0;
            currPos = (char) (charIndex+'a');
        }

        currPos = 'r';

        System.out.println(optimisedProgram);
        for (int i = 0; i < optimisedProgram.length(); i++) {
            System.out.println(distanceMap[currPos-'a'][optimisedProgram.charAt(i)-'a']);
            res += distanceMap[currPos - 'a'][optimisedProgram.charAt(i) - 'a'];
            currPos = optimisedProgram.charAt(i);
        }

        System.out.println(res);

    }
}
