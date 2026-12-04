package io.github.pyspud.adventof.code2026.day3;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.FieldSource;

class TestFoggyForest {
    // Part 1
    // The map is a grid where each position either contains a tree (#) or just ground (.).
    // Your job is to count the number of times that four trees occur exactly
    // at the four corners of a grid-aligned square.

    // For example, each of these small maps contains one square:

    static final List<String> ONE_SQUARE_MAP1 = List.of("#...#",
                                                        ".....",
                                                        ".....",
                                                        ".....",
                                                        "#...#");

    static final List<String> ONE_SQUARE_MAP2 = List.of(".#..#",
                                                        ".....",
                                                        ".....",
                                                        ".#..#",
                                                        ".....");

    static final List<String> ONE_SQUARE_MAP3 = List.of(".....",
                                                        ".....",
                                                        ".##..",
                                                        ".##..",
                                                        ".....");

    static final List<String> ONE_SQUARE_MAP4 = List.of("#.###",
                                                        ".##.#",
                                                        "##.##",
                                                        ".#.#.",
                                                        ".##.#");

    static final List<List<String>> ONE_SQUARE_MAPS = List.of(
        ONE_SQUARE_MAP1, ONE_SQUARE_MAP2, ONE_SQUARE_MAP3, ONE_SQUARE_MAP4);

    @ParameterizedTest
    @FieldSource("ONE_SQUARE_MAPS")
    void shouldFindOneSquare(List<String> lines) {
        var forrest = new FoggyForest(lines);
        assertThat(forrest.squares()).isEqualTo(1);
    }

    // These maps each contain two squares:
    static final List<String> TWO_SQUARES_MAP1 = List.of("#..#",
                                                         ".##.",
                                                         ".##.",
                                                         "#..#");

    static final List<String> TWO_SQUARES_MAP2 = List.of("#...#",
                                                         ".....",
                                                         "..#.#",
                                                         ".....",
                                                         "#.#.#");

    static final List<String> TWO_SQUARES_MAP3 = List.of("#...#..",
                                                         ".......",
                                                         "..#...#",
                                                         ".......",
                                                         "#...#..",
                                                         ".......",
                                                         "..#...#");

    static final List<String> TWO_SQUARES_MAP4 = List.of(".##..",
                                                         ".##.#",
                                                         ".....",
                                                         "#.##.",
                                                         "..##.");

    static final List<List<String>> TWO_SQUARES_MAPS = List.of(
        TWO_SQUARES_MAP1, TWO_SQUARES_MAP2, TWO_SQUARES_MAP3, TWO_SQUARES_MAP4);
    @ParameterizedTest
    @FieldSource("TWO_SQUARES_MAPS")
    void shouldFindTwoSquares(List<String> lines) {
        var forrest = new FoggyForest(lines);
        assertThat(forrest.squares()).isEqualTo(2);
    }

    // This map contains 5 squares (four small and one large):
    static final List<String> FIVE_SQUARES_MAP = List.of("#.#.#",
                                                        ".....",
                                                        "#.#.#",
                                                        ".....",
                                                        "#.#.#");
    @Test
    void shouldFindFiveSquares() {
        var forrest = new FoggyForest(FIVE_SQUARES_MAP);
        assertThat(forrest.squares()).isEqualTo(5);
    }

    // This map contains 30 squares:
    static final List<String> THIRTY_SQUARES_MAP = List.of("#####",
                                                          "#####",
                                                          "#####",
                                                          "#####",
                                                          "#####");
    @Test
    void shouldFindThirtySquares() {
        var forrest = new FoggyForest(THIRTY_SQUARES_MAP);
        assertThat(forrest.squares()).isEqualTo(30);
    }
}
