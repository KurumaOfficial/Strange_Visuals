package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

final class WatermarkCpuSamplerTest {

    @Test
    void onlyStartsTheSourceForAVisiblePartAndRetainsTheTwentyTickPeriod() {
        Queue<Runnable> queue = new ArrayDeque<>();
        AtomicInteger initialized = new AtomicInteger();
        AtomicInteger reads = new AtomicInteger();
        WatermarkData.CpuSampler sampler = new WatermarkData.CpuSampler(queue::add, () -> {
            initialized.incrementAndGet();
            return () -> reads.incrementAndGet() == 1 ? 0.375 : 0.25;
        });

        for (int tick = 0; tick < 40; tick++) {
            assertEquals(0.0, sampler.sample(false));
        }
        assertTrue(queue.isEmpty());
        assertEquals(0.0, sampler.sample(true));
        assertEquals(1, queue.size());
        assertEquals(0, initialized.get());

        queue.remove().run();
        for (int tick = 1; tick < 20; tick++) {
            assertEquals(37.5, sampler.sample(true));
            assertTrue(queue.isEmpty());
        }
        assertEquals(37.5, sampler.sample(true));
        assertEquals(1, queue.size());
        queue.remove().run();
        assertEquals(25.0, sampler.sample(true));
        assertEquals(1, initialized.get());
    }

    @Test
    void disableAndReenableWhileReadingKeepsOneSlotAndDiscardsTheOldResult() throws InterruptedException {
        Queue<Runnable> queue = new ArrayDeque<>();
        CountDownLatch started = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        AtomicInteger reads = new AtomicInteger();
        WatermarkData.CpuSampler sampler = new WatermarkData.CpuSampler(queue::add, () -> () -> {
            if (reads.incrementAndGet() == 1) {
                started.countDown();
                try {
                    release.await();
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                }
                return 0.75;
            }
            return 0.5;
        });

        sampler.sample(true);
        Thread worker = Thread.ofPlatform().daemon().start(queue.remove());
        try {
            assertTrue(started.await(5, TimeUnit.SECONDS));
            sampler.pause();
            for (int tick = 0; tick < 40; tick++) {
                assertEquals(0.0, sampler.sample(true));
            }
            assertTrue(queue.isEmpty());
        } finally {
            release.countDown();
            worker.join(5000);
        }
        assertFalse(worker.isAlive());

        assertEquals(0.0, sampler.sample(true));
        assertEquals(1, queue.size());
        queue.remove().run();
        assertEquals(50.0, sampler.sample(true));
        assertEquals(2, reads.get());
    }

    @Test
    void theNativeUnavailableSentinelStillDisplaysZero() {
        Queue<Runnable> queue = new ArrayDeque<>();
        WatermarkData.CpuSampler sampler = new WatermarkData.CpuSampler(queue::add, () -> () -> -1.0);
        sampler.sample(true);
        queue.remove().run();
        assertEquals(0.0, sampler.sample(true));
    }
}
