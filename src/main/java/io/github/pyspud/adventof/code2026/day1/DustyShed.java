package io.github.pyspud.adventof.code2026.day1;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;

import io.github.pyspud.adventof.code2026.Utils;

public class DustyShed {

    Counts inputCounts;

    public DustyShed(String inputFile) {
        var input = Utils.inputLines(inputFile);

        this.inputCounts = new Counts(input);
    }

    public long multiplyMostCommonIds(int num) {
        return this.inputCounts.mostCommonIds(num).stream()
                    .mapToLong(Long::valueOf)
                    .reduce(1l,(a,b) -> a*b);
    }

    public long multiplyLeastCommonIds(int num) {
        return this.inputCounts.leastCommonIds(num).stream()
                    .mapToLong(Long::valueOf)
                    .reduce(1l,(a,b) -> a*b);
    }

    static class Counts {
        Map<String, Integer> integerCounts = new HashMap<>();
        
        Counts(Stream<String> collection) {
            super();
            collection.forEach(this::add);
        }

        Counts(Collection<String> collection) {
            super();
            collection.forEach(this::add);
        }
        
        void add(String id) {
            var newCount = integerCounts.getOrDefault(id, Integer.valueOf(0)).intValue() + 1;
            integerCounts.put(id, Integer.valueOf(newCount));
        }
        
        Set<String> mostCommonIds(int num) {
            if (num > integerCounts.size()) {
                return integerCounts.keySet();
            }
            var values = new TreeSet<Integer>(integerCounts.values());
            var mostCommonValues = values.descendingSet().stream().limit(num).toList();
            var mostCommonIds = mostCommonValues.stream()
                    .flatMap(id -> integerCounts.entrySet().stream()
                            .filter(e -> e.getValue().equals(id))
                            .map(Map.Entry::getKey))
                    .limit(num)
                    .toList();

            return new HashSet<String>(mostCommonIds);
        }
        
        Set<String> leastCommonIds(int num) {
            if (num > integerCounts.size()) {
                return integerCounts.keySet();
            }
            var values = new TreeSet<Integer>(integerCounts.values());
            var leastCommonValues = values.stream().limit(num).toList();
            var leastCommonIds = leastCommonValues.stream()
                    .flatMap(id -> integerCounts.entrySet().stream()
                            .filter(e -> e.getValue().equals(id))
                            .map(Map.Entry::getKey))
                    .limit(num)
                    .toList();

            return new HashSet<String>(leastCommonIds);
        }
    }
}
