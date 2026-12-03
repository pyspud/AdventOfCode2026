package io.github.pyspud.adventof.code2026.day2;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TestFulminatingFarmland {
    // Part 1
    // The **waypoints** appear in a repeating pattern of six colors:
    // red (r), orange (o), yellow (y), green (g), blue (b), and violet (v).
    // The robot starts at a red waypoint. So, the first few waypoints look like this:

    // roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv...

    // - r = 0,6,...
    // - o = 1,7,...
    // - y = 2,8,...
    // - g = 3,9,...
    // - b = 4,10,...
    // - v = 5,11,...

    // The robot has a **program** (your puzzle input) which tells it which color of waypoint to go to next.
    // The robot always goes to the very next waypoint of the indicated color.
    // So, if the robot were at a red waypoint,
    // an instruction of o would cause it to travel a distance of 1 (to the waypoint directly in front of it),
    // while an instruction of r would cause it to travel a distance of 6 before it found the next red waypoint.
    @ParameterizedTest(name = "{index} ==> distance travelled from start waypoint {0} with program {1} is {2}")
    @CsvSource({ """
            r, o, 1,
            r, y, 2,
            r, g, 3,
            r, b, 4,
            r, v, 5,
            r, r, 6,
            o, r, 5,
            y, r, 4,
            g, r, 3,
            b, r, 2,
            v, r, 1,
            o, b, 3,
            b, b, 6,
            b, v, 1,
            v, b, 5,
            """
    })
    void shouldFindDistanceTravelledBetweenWaypoints(char start, char program, int expectedDistance) {
        var distanceTravelled = FulminatingFarmland.distanceTravelled(start, program);
        assertThat(distanceTravelled).isEqualTo(expectedDistance);
    }

    // Here are a few more examples of a robot with program:
    // `obbvb`  would travel a total distance of 16.
    // `roygbv` would travel a total distance of 11.
    // `vbgyor` would travel a total distance of 30.
    // `vvvvvv` would travel a total distance of 35.

    @ParameterizedTest(name = "{index} ==> A program {0} would travel distance of {1}")
    @CsvSource({ """
            obbvb, 16,
            roygbv, 11,
            vbgyor, 30,
            vvvvvv, 35,
            """
    })
    void shouldFindDistanceTravelledWithProgram(String program, long expectedDistance) {
        var distanceTravelled = new FulminatingFarmland(program).totalDistance();
        assertThat(distanceTravelled).isEqualTo(expectedDistance);
    }

    // Part 2
    // So, your job is to rearrange the colors in the robot's program so that each color causes the robot to move
    // as far as possible. For example, suppose the robot had an initial program of `rybryb`:

    // The robot starts at a red waypoint.
    // The first instruction in the rearranged program could be r (distance 6), y (distance 2), or b (distance 4), so
    // the first instruction should be r.
    // The next instruction could again be r (distance 6), y (distance 2), or b (distance 4),
    // so the next instruction should be r.
    // Next, there are no more r instructions left to use; the options are y (distance 2) or b (distance 4).
    // So, the next instruction should be b.
    // Now, the options are b (distance 6) or y (distance 4),
    // so the next instruction should again be b.
    // Finally, the only instructions left are all y,
    // so the last two instructions will both be y (distance 4, then distance 6).
    // So, the program `rybryb` could be rearranged into `rrbbyy`, giving a total distance of 32.

    // Here are a few more examples:

    // The program `vrvbvg` could be rearranged into `rvvvbg`, a total distance of 33.
    // The program `groovyyoyo` could be rearranged for a total distance of 55.
    // The program `roygbvroygbvroygbv` could be rearranged for a total distance of 103.

    @ParameterizedTest(name = "{index} ==> A rearranged program {0} would be {1}")
    @CsvSource({"""
        rybryb, rrbbyy,
        vrvbvg, rvvvbg,
        """
    })
    void shouldFindDistanceTravelledWithRearrangedProgram(String program, String expectedRearranged) {
        var rearranged = new FulminatingFarmland(program).rearrange().program();
        assertThat(rearranged).isEqualTo(expectedRearranged);
    }

    @ParameterizedTest(name = "{index} ==> A rearranged program {0} would travel distance of {1}")
    @CsvSource({"""
        rybryb, 32,
        vrvbvg, 33,
        groovyyoyo, 55,
        roygbvroygbvroygbv, 103,
        """
    })
    void shouldFindDistanceTravelledWithRearrangedProgram(String program, long expectedDistance) {
        var distanceTravelled = new FulminatingFarmland(program).rearrange().totalDistance();
        assertThat(distanceTravelled).isEqualTo(expectedDistance);
    }
}
