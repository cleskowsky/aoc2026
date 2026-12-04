package aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class Day1 {

    class Box implements Comparable<Box> {
        int id;
        int count;

        Box(int id, int count) {
            this.id = id;
            this.count = count;
        }

        @Override
        public int compareTo(Box other) {
            return Integer.compare(this.count, other.count);
        }

        @Override
        public String toString() {
            return "Box{" +
                    "id=" + id +
                    ", count=" + count +
                    '}';
        }
    }

    public static void main(String[] args) throws IOException {

        // define sample input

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

        var boxes = parseInput(sampleInput);

        System.out.println("Boxes: " + boxes);
        System.out.println("Boxes sorted by count: " + boxes.stream().sorted().toList());

        // read puzzle input from file

        var puzzleInput = Files.readAllLines(Path.of("src/main/resources/puzzle_data/day1.txt"));

        boxes = parseInput(puzzleInput);

        // part a

        var top3 = boxes.stream().sorted(Collections.reverseOrder()).limit(3).toList();
        System.out.println("Top 3 boxes: " + top3);
        System.out.println(
                "Product of top 3 ids: " + top3.stream().mapToInt(box -> box.id).reduce(1, (a, b) -> a * b));

        // part b

        var bottom3 = boxes.stream().sorted().limit(3).toList();
        System.out.println("Bottom 3 boxes: " + bottom3);
        System.out.println(
                "Product of bottom 3 ids: " + bottom3.stream().mapToInt(box -> box.id).reduce(1, (a, b) -> a * b));
    }

    static List<Box> parseInput(List<String> input) {
        var boxes = new HashMap<Integer, Integer>();
        input.forEach(boxId -> boxes.merge(Integer.parseInt(boxId), 1, Integer::sum));
        return boxes.entrySet().stream()
                .map(entry -> new Day1().new Box(entry.getKey(), entry.getValue()))
                .toList();
    }
}
