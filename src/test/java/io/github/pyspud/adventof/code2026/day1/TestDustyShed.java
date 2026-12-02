package io.github.pyspud.adventof.code2026.day1;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

class TestDustyShed {
    // Maybe there's a faster way to find what they're looking for: identify the
    // three most common IDs in the list.
    // 
    // For example:
    static final List<String> EXAMPLE_LIST_DISTINCT_COUNTS = List.of("57", "57", "55", "57", "76", "78",
            "57", "45", "43", "78", "43", "76", "43", "78", "57", "45", "57", "76", "43", "43", "76");
    // For test case when list has 76 and 56 with same count
    static final List<String> EXAMPLE_LIST_DUPLICATE_COUNTS = List.of( "57", "55", "57", "76", "78",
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
    void shouldIdentifyMultipleOfTop3() {
        var counts = new DustyShed.Counts(EXAMPLE_LIST_DISTINCT_COUNTS);
        var commonIdsMultiple = counts.multiplyMostCommonIds(3);
        assertThat(commonIdsMultiple).isEqualTo(186276);
    }
}
