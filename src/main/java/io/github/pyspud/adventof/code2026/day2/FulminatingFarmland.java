package io.github.pyspud.adventof.code2026.day2;

import java.util.List;

import io.github.pyspud.adventof.code2026.Utils;

public record FulminatingFarmland(String program){
    
    public long totalDistance() {
        var location = 'r';
        var sum = 0l;
        for (var c : program.toCharArray()) {
            sum += distanceTravelled(location, c);
            location = c;
        }
        return sum;
    }

    public FulminatingFarmland rearrange() {
        var orderWanted = List.of( "r", "v", "b", "g", "y", "o" );
        var arrangedProgram = new StringBuilder();

        for (var instruction : orderWanted) {
            int num = (int) program.chars().filter(c -> c == instruction.codePointAt(0)).count();
            arrangedProgram.repeat(instruction, num);
        }
        return new FulminatingFarmland(arrangedProgram.toString());
    }

    public static FulminatingFarmland fromResource(String resource) {
        var program = Utils.inputLines(resource).findFirst().orElse("");
        return new FulminatingFarmland(program);
    }

    static int distanceTravelled(char start, char step) {
        var startValue = waypointValue(start);
        var stepValue = waypointValue(step);
        if (stepValue <= startValue) {
            return 6 + stepValue - startValue;
        }
        return stepValue - startValue;
    }

    
    static int waypointValue(int codePoint) {
        return waypointValue(Character.toChars(codePoint)[0]);
    }

    @SuppressWarnings("java:S112")
    static int waypointValue(char waypoint) {
        return switch (waypoint) {
            case 'r' -> 0;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5 ;
            default -> throw new RuntimeException(waypoint + " Not valid");
        };
    }
}
