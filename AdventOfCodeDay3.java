package DSa.AdventOfCode;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AdventOfCodeDay3 {
    public static void main() throws IOException {
        File file = new File("C:\\Users\\5221fj\\IdeaProjects\\dsa\\src\\DSa\\input.txt");
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));

        List<String> forest = new ArrayList<>();
        String line;
        while(true){
            line = bufferedReader.readLine();
            if(line == null)
                break;
            forest.add(line);
        }

        int squares = 0;

        for (int i = 0; i < forest.size()-1; i++) {
            for (int j = 0; j < forest.get(0).length()-1; j++) {
                if(forest.get(i).charAt(j) == '.')
                    continue;
                for (int squareSize = 1; squareSize < forest.size() - Math.max(i,j); squareSize++) {
                    if(forest.get(i+squareSize).charAt(j) == '#' && forest.get(i).charAt(j+squareSize) == '#' && forest.get(i+squareSize).charAt(j+squareSize) == '#') squares++;
                    for (int k = 1; k < forest.size()-squareSize; k++) {
                        int p1X = i+k;
                        int p1Y = j+squareSize;

                        int p2X = p1X+squareSize;
                        int p2Y = p1Y-k;

                        int p3X = p2X - k;
                        int p3Y = p2Y - squareSize;
                        if(p1X >= forest.size() || p1Y >= forest.size() || p2X >= forest.size() || p2Y < 0 || p3X < 0 || p3X >= forest.size() || p3Y < 0 || p3Y >= forest.size())
                            continue;
                        if(forest.get(p1X).charAt(p1Y) == '#' && forest.get(p2X).charAt(p2Y) == '#' && forest.get(p3X).charAt(p3Y) == '#') squares++;
                    }
                }
            }
        }

        System.out.println(squares);

    }
}
