package io.github.pyspud.adventof.code2026;

import io.github.pyspud.adventof.code2026.day1.DustyShed;

/**
 * Hello world!
 *
 */
class App 
{
    void main()
    {
        IO.println("= Advent of Code 2026");
        var day1 = new DustyShed("/io/github/pyspud/adventof/code2026/day1/input.txt");
        var day1part1 = day1.multiplyMostCommonIds(3);
        IO.println("== Day1: Dusty Shed");
        IO.println("What do you get if you multiply together the three IDs which appear most often? = " + day1part1);
        var day1part2 = day1.multiplyLeastCommonIds(3);
        IO.println("What do you get if you multiply together the three IDs which appear least often? = " +day1part2);
    }
}
