package io.github.pyspud.adventof.code2026.day1;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

class TestDustyShed {
    // Part 1
    // Maybe there's a faster way to find what they're looking for: identify the
    // three most common IDs in the list.
    // 
    // For example:
    static final List<String> EXAMPLE_LIST_DISTINCT_COUNTS = List.of("57", "57", "55", "57", "76", "78",
            "57", "45", "43", "78", "43", "76", "43", "78", "57", "45", "57", "76", "43", "43", "76");
    // For test case when list has 76 and 56 with same most common count
    // For test case when list has 45 and 55 with same least common count
    static final List<String> EXAMPLE_LIST_DUPLICATE_COUNTS = List.of( "55", "57", "55", "57", "76", "78",
            "57", "45", "43", "78", "43", "76", "43", "78", "57", "45", "57", "76", "43", "43", "76");

    @Test
    void shouldFindMostCommonIds() {
        var counts = new DustyShed.Counts(EXAMPLE_LIST_DISTINCT_COUNTS);
        Set<String> mostCommonIds = counts.mostCommonIds(3);
        assertThat(mostCommonIds).containsExactlyInAnyOrder("76", "57", "43");
    }

    @Test
    void shouldFindMostCommonIdsFromStream() {
        var counts = new DustyShed.Counts(EXAMPLE_LIST_DISTINCT_COUNTS.stream());
        Set<String> mostCommonIds = counts.mostCommonIds(3);
        assertThat(mostCommonIds).containsExactlyInAnyOrder("76", "57", "43");
    }

    @Test
    void shouldFindMostCommonIdsWhenDuplicateCounts() {
        var counts = new DustyShed.Counts(EXAMPLE_LIST_DUPLICATE_COUNTS.stream());
        Set<String> mostCommonIds = counts.mostCommonIds(3);
        assertThat(mostCommonIds).containsExactlyInAnyOrder("76", "57", "43");
    }
    
    // In this list, the three most common IDs are 76, 57, and 43. Surely, these are
    // the IDs for the gizmos, contraptions, and apparatuses!
    // (Multiplying these IDs together gives 186276.)
    @Test
    void shouldIdentifyMultipleOfMostCommon3() {
        var counts = new DustyShed("/io/github/pyspud/adventof/code2026/day1/test.txt");
        var commonIdsMultiple = counts.multiplyMostCommonIds(3);
        assertThat(commonIdsMultiple).isEqualTo(186276);
    }

    // Part 2
    // This time, you'll need to identify the three least common IDs in the list. In the example list above,
    // the three least common IDs are 45, 78, and 55; these multiply together to produce 193050.

    @Test
    void shouldFindLeastCommonIds() {
        var counts = new DustyShed.Counts(EXAMPLE_LIST_DISTINCT_COUNTS);
        Set<String> leastCommonIds = counts.leastCommonIds(3);
        assertThat(leastCommonIds).containsExactlyInAnyOrder("45", "78", "55");
    }

    @Test
    void shouldFindLeastCommonIdsFromStream() {
        var counts = new DustyShed.Counts(EXAMPLE_LIST_DISTINCT_COUNTS.stream());
        Set<String> leastCommonIds = counts.leastCommonIds(3);
        assertThat(leastCommonIds).containsExactlyInAnyOrder("45", "78", "55");
    }

    @Test
    void shouldFindLeastCommonIdsWhenDuplicateCounts() {
        var counts = new DustyShed.Counts(EXAMPLE_LIST_DUPLICATE_COUNTS.stream());
        Set<String> leastCommonIds = counts.leastCommonIds(3);
        assertThat(leastCommonIds).containsExactlyInAnyOrder("45", "78", "55");
    }

    @Test
    void shouldIdentifyMultipleOfLeastCommon3() {
        var counts = new DustyShed("/io/github/pyspud/adventof/code2026/day1/test.txt");
        var commonIdsMultiple = counts.multiplyLeastCommonIds(3);
        assertThat(commonIdsMultiple).isEqualTo(193050);
    }
}
