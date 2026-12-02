package dev.kuruma.render.frame;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** A depth snapshot is wanted exactly while some feature holds a lease, and nothing is made without one (ADR-0359). */
class FrameDepthLeaseTest {

    @Test
    void nothingIsWantedUntilAFeatureAsks() {
        for (FrameDepth.Point point : FrameDepth.Point.values()) {
            assertFalse(FrameDepth.wanted(point));
            assertNull(FrameDepth.view(point), "no request, no snapshot");
        }
    }

    @Test
    void aPointIsWantedWhileAnyLeaseIsOpen() {
        FrameDepth.Lease first = FrameDepth.request(FrameDepth.Point.SCENE);
        FrameDepth.Lease second = FrameDepth.request(FrameDepth.Point.SCENE);
        assertTrue(FrameDepth.wanted(FrameDepth.Point.SCENE));
        assertFalse(FrameDepth.wanted(FrameDepth.Point.TERRAIN), "another point stays unasked");
        first.close();
        assertTrue(FrameDepth.wanted(FrameDepth.Point.SCENE), "two features share one snapshot");
        second.close();
        assertFalse(FrameDepth.wanted(FrameDepth.Point.SCENE));
    }

    @Test
    void closingALeaseTwiceGivesUpOnlyItsOwnRequest() {
        FrameDepth.Lease mine = FrameDepth.request(FrameDepth.Point.FRAME);
        FrameDepth.Lease theirs = FrameDepth.request(FrameDepth.Point.FRAME);
        mine.close();
        mine.close();
        assertTrue(FrameDepth.wanted(FrameDepth.Point.FRAME));
        theirs.close();
        assertFalse(FrameDepth.wanted(FrameDepth.Point.FRAME));
    }

    @Test
    void aFrameWithNoSnapshotsAndNoRequestsDoesNothing() {
        FrameDepth.beginFrame();
        FrameDepth.releaseAll();
        assertNull(FrameDepth.view(FrameDepth.Point.FRAME));
    }
}
