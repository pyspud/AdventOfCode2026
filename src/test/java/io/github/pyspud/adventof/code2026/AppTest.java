package io.github.pyspud.adventof.code2026;


import static org.assertj.core.api.Assertions.assertThat;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest 
{
    /**
     * Rigorous Test :-)
     */
    @Test
    void shouldUseZGC()
    {
        List<GarbageCollectorMXBean> gcMxBeans = ManagementFactory.getGarbageCollectorMXBeans();

        // for (GarbageCollectorMXBean gcMxBean : gcMxBeans) {
        //         System.out.println(gcMxBean.getName());
        // }

        assertThat( gcMxBeans ).isNotEmpty().allMatch(b->b.getName().startsWith("ZGC"));
    }
}
