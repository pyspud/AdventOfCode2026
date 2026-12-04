package io.github.pyspud.adventof.code2026.day3;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.github.pyspud.adventof.code2026.Utils;

public class FoggyForest {

    int rows;
    int columns;
    Set<Tree> forrest;

    public static FoggyForest fromResource(String resource) {
        var input = Utils.inputLines(resource).toList();
        return new FoggyForest(input);
    }

    public FoggyForest(List<String> input) {
        this.forrest = new HashSet<>();
        this.rows = input.size();
        this.columns = input.get(0).length();

        for (int l = 0; l < rows; l++) {
            for (int c = 0; c < columns; c++) {
                if ('#' == input.get(l).charAt(c)) {
                    forrest.add(new Tree(l, c));
                }
            }
        }
    }

    int squaresFrom(Tree t) {
        int squaresFound = 0;
        int maxSize = Math.max(this.rows - t.row(), this.columns - t.column());
        for (int i = 1; i < maxSize; i++) {
            var topRight = new Tree(t.row() + i, t.column());
            var bottomRight = new Tree(t.row() + i, t.column() + i);
            var bottomLeft = new Tree(t.row(), t.column() + i);

            if (forrest.contains(topRight) && forrest.contains(bottomRight) && forrest.contains(bottomLeft)) {
                squaresFound++;
            }
        }
        return squaresFound;
    }

    public int squares() {
        return forrest.stream()
                .mapToInt(this::squaresFrom)
                .sum();
    }

    public int rotatedSquares() {
        // TODO Skip for now.
        return 0;
    }
}
