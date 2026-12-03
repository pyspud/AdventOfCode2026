package io.github.pyspud.adventof.code2026.day2;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TestFulminatingFarmland {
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
    @CsvSource({"""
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
    @CsvSource({"""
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

}
