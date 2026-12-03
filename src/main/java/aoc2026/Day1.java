package aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;

public class Day1 {
    public static void main(String[] args) throws IOException {

        var sampleInput = List.of(
                "57",
                "57",
                "55",
                "57",
                "76",
                "78",
                "57",
                "45",
                "43",
                "78",
                "43",
                "76",
                "43",
                "78",
                "57",
                "45",
                "57",
                "76",
                "43",
                "43",
                "76");

        System.out.println(partA(sampleInput));

        // part a

        var data = Files.readAllLines(Path.of("src/main/resources/puzzle_data/day1.txt"));
        System.out.println(partA(data));

        // part b
    }

    static long partA(List<String> input) {

        // count number of boxes by id

        var boxesCounter = new HashMap<Integer, Integer>();
        input.forEach(boxId -> boxesCounter.merge(Integer.parseInt(boxId), 1, Integer::sum));
        System.out.println("Number of boxes by id: " + boxesCounter);

        // sort by count

        var boxesByCount = boxesCounter.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .toList();
        System.out.println("Boxes sorted by count: " + boxesByCount);

        // print top 3

        var top3 = boxesByCount.subList(0, Math.min(3, boxesByCount.size()));
        System.out.println("Top 3 boxes: " + top3);

        // multiply keys of top 3 boxes

        System.out.println("Type of first top 3 box: " + top3.getFirst().getClass()); // type HashMap$Node
        System.out.println("Type of key for first top 3 box: " + top3.getFirst().getKey().getClass()); // type Integer

        var product = top3.stream().mapToInt(entry -> entry.getKey()).reduce(1, (a, b) -> a * b);

        return product;
    }
}
