package io.github.pyspud.adventof.code2026;

import io.github.pyspud.adventof.code2026.day1.DustyShed;
import io.github.pyspud.adventof.code2026.day2.FulminatingFarmland;
import io.github.pyspud.adventof.code2026.day3.FoggyForest;

class App 
{
    void main()
    {
        IO.println("= Advent of Code 2026");
        var day1 = new DustyShed("/io/github/pyspud/adventof/code2026/day1/input.txt");
        var day1part1 = day1.multiplyMostCommonIds(3);
        IO.println("--- Day1: Dusty Shed ---");
        IO.println("What do you get if you multiply together the three IDs which appear most often? = " + day1part1);
        var day1part2 = day1.multiplyLeastCommonIds(3);
        IO.println("What do you get if you multiply together the three IDs which appear least often? = " + day1part2);
        
        IO.println("--- Day 2: Fulminating Farmland ---");
        var day2 = FulminatingFarmland.fromResource("/io/github/pyspud/adventof/code2026/day2/input.txt");
        var day2part1 = day2.totalDistance();
        IO.println("Starting at a red waypoint, what distance would the program cause the robot to travel? = "+ day2part1);
        var day2part2 = day2.rearrange().totalDistance();
        IO.println("Starting at a red waypoint, what distance would the rearranged program cause the robot to travel? = "+ day2part2);

        IO.println("--- Day 3: Foggy Forest ---");
        var day3 = FoggyForest.fromResource("/io/github/pyspud/adventof/code2026/day3/input.txt");
        var day3part1 = day3.squares();
        IO.println("How many squares does the map contain? = " + day3part1);
        IO.println("Allowing for rotated squares, how many squares does the map contain? = ???"); // TODO Skip for now.
    }
}
