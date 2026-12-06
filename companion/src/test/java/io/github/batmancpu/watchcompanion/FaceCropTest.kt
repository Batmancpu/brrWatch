package io.github.batmancpu.watchcompanion
import org.junit.Assert.*
import org.junit.Test

class FaceCropTest {
    @Test fun coverAndPanStayInsideImage() {
        for (z in listOf(1f, 2f, 5f)) for (x in listOf(-1f, 0f, 1f)) for (y in listOf(-1f, 0f, 1f)) {
            val rect = FaceLab.cropRect(800, 450, 240f, 286f, FaceCrop(z,x,y))
            assertTrue(rect.left <= 0.01f && rect.top <= 0.01f)
            assertTrue(rect.left + rect.width >= 239.99f)
            assertTrue(rect.top + rect.height >= 285.99f)
        }
    }
    @Test fun physicalFallbackIsTheReported240By286Display() {
        assertEquals(240, FaceLab.PREVIEW_WIDTH)
        assertEquals(286, FaceLab.PREVIEW_HEIGHT)
        val exact = FaceLab.cropRect(240, 286, 240f, 286f, FaceCrop())
        assertEquals(0f, exact.left, 0.01f)
        assertEquals(0f, exact.top, 0.01f)
        assertEquals(240f, exact.width, 0.01f)
        assertEquals(286f, exact.height, 0.01f)
    }

    @Test fun pinchKeepsTheImagePointUnderTheCentroidStationary() {
        val sourceW = 400
        val sourceH = 200
        val viewportW = 240f
        val viewportH = 286f
        val oldCrop = FaceCrop(zoom = 1.5f, x = .2f, y = -.1f)
        val centroidX = 171f
        val centroidY = 103f
        val old = FaceLab.cropRect(sourceW, sourceH, viewportW, viewportH, oldCrop)
        val sourceX = (centroidX - old.left) / old.width
        val sourceY = (centroidY - old.top) / old.height

        val next = FaceLab.transformCrop(sourceW, sourceH, viewportW, viewportH,
            oldCrop, centroidX, centroidY, 0f, 0f, 1.7f)
        val rect = FaceLab.cropRect(sourceW, sourceH, viewportW, viewportH, next)
        assertEquals(centroidX, rect.left + sourceX * rect.width, 0.01f)
        assertEquals(centroidY, rect.top + sourceY * rect.height, 0.01f)
    }

    @Test fun panMovesTheImageWithTheFingerAndClampsToCoveredBounds() {
        val sourceW = 800
        val sourceH = 1200
        val viewportW = 240f
        val viewportH = 286f
        val crop = FaceCrop(zoom = 2f)
        val old = FaceLab.cropRect(sourceW, sourceH, viewportW, viewportH, crop)
        val moved = FaceLab.transformCrop(sourceW, sourceH, viewportW, viewportH,
            crop, 120f, 143f, 20f, -12f, 1f)
        val next = FaceLab.cropRect(sourceW, sourceH, viewportW, viewportH, moved)
        assertEquals(20f, next.left - old.left, 0.01f)
        assertEquals(-12f, next.top - old.top, 0.01f)
        val clamped = FaceLab.transformCrop(sourceW, sourceH, viewportW, viewportH,
            moved, 120f, 143f, 10000f, 10000f, 2f)
        assertTrue(clamped.zoom <= 5f)
        assertTrue(clamped.x in -1f..1f)
        assertTrue(clamped.y in -1f..1f)
    }

    @Test fun portraitAndLandscapeShareTheSameTarget() {
        val portrait = FaceLab.cropRect(300, 900, 240f, 286f, FaceCrop())
        val landscape = FaceLab.cropRect(900, 300, 240f, 286f, FaceCrop())
        assertEquals(240f, portrait.width, 0.01f)
        assertEquals(286f, landscape.height, 0.01f)
    }
}
