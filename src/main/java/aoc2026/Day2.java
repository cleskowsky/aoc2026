package aoc2026;

public class Day2 {
    public static void main(String[] args) {
        System.out.println("Hello, Day 2!");

        // String waypoints = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv";

        // assert finalPos(waypoints, "vbgyor") == 30;
        // assert finalPos(waypoints, "roygbv") == 11;
        // assert finalPos(waypoints, "vvvvvv") == 35;

        // part a

        var puzzleInput = "orbvbrvbovbrbvrbbvgbrroogroogbvrgrvgvbvobboovbobbogbgrrvrgrvbogvgbgvbobvrobrvggbrvvbovbvbvvrvovvgrvrgrgoovvgrogbvogvgbbvovgggrvgvgggogovvgoorvgovvvvgrvbgggorbgogbovovvggvgorvvvorbrbrrbbgogggboroggrrgbvrrrbovvrvggvbovgrrrvvovgoovvobovggrrvbvobbvrvggvbovbvgogbrrorogrbrvvgrvgoborbbroogogovvovvoogovbrrovvbobrvgvooovgvvobrovgvgvvbvgvbrbvvbrorvogbbrrgbbbgrbbgvggobrvbbboggororvvgbobvvoogbrgrogrrrvorvgborvbobvvrbbbrgbbrbvbvgbvvvggorvgrvrbgorogrvvrbvvogbobggvgvgrvggoogggvgvvrvbgvvgbvovvrbbrvggbbvvgbgbgoorgobbvbobrorvobvovvvrrgovrgvvbgggrrrggbgrgrrggvorvgvovobrgbvgrgggbvvogbgoovbgbgrbgvgrvbvrvvovvrvoborovvrrbvvgobbrborvogrvbbrgbrbrbrbbbgbbovvrbvgvvobgboogrrgvogrvoorvobgroovrrgrobvvgovbvovggrovovgvvbggrvrrgvgbbrvrbvrogbrgbvoovvbovovbrvrrororvvbbvrvbgvvgobbgvovvbvbogvvrrrvbbvvgvbrgborgrvrboovvgbvbrvbrvorrrorrrvvobovbobobrbbbgbgvgggbrgvrrvggrogvbgvbrrvbrbobrrvrgogooggovovvrrrobvgrgooggvgogrrooovgrovgvrbgvogovgvogorobogvgrrogbgvgovbvbbvbgbbvvgoovvvgrgvgbvoborrorvbbvbvgbvvogboogogvobgggroogro";

        // the robot's waypoints string is a repeating pattern of "roygbv" (red, orange,
        // yellow, green, blue, violet)
        // if i have 2 repeats of the pattern i can count steps between any 2
        // colours (eg rr, vb, etc)

        var waypoints = "roygbvroygbv";

        int sum = 0;

        var start = "r";
        // var prg = start + "roygbv";
        var prg = start + puzzleInput;
        for (int i = 0; i < prg.length() - 1; i++) {
            var c1 = prg.charAt(i);
            var c2 = prg.charAt(i + 1);
            var i1 = waypoints.indexOf(c1);
            var i2 = waypoints.indexOf(c2, i1 + 1);
            System.out.println("c1: " + c1 + ", c2: " + c2 + ", i1: " + i1 + ", i2: " + i2);
            sum += (i2 - i1);
        }

        System.out.println("Part a: " + sum);

    }

    static int finalPos(String waypoints, String prg) {
        int pos = 0;
        for (char c : prg.toCharArray()) {
            pos = waypoints.indexOf(c, pos + 1);
        }
        return pos;
    }
}
