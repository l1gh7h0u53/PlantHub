/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example

import com.example.data.model.GrowthStage
import com.example.data.model.PhotoEntry
import com.example.ui.components.calculateTimelineChartPoints
import com.example.ui.components.computeTimelinePointX
import com.example.ui.components.computeWavyGaugeGeometry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies Photo Vault elapsed-day analytics math and true RTL mirroring of both the
 * progression line chart and the wavy photoperiod progress bar.
 */
class VaultTimelineAnalyticsTest {

    @Test
    fun calculateTimelineChartPoints_emptyList_returnsEmpty() {
        val points = calculateTimelineChartPoints(emptyList())
        assertTrue(points.isEmpty())
    }

    @Test
    fun calculateTimelineChartPoints_singlePhoto_hasZeroElapsedDays() {
        val single = PhotoEntry(
            id = 1L,
            plantId = 100L,
            timestamp = 1000000L,
            imageUri = "/mock/path/1.jpg",
            dayNumber = 1,
            stage = GrowthStage.SEEDLING
        )

        val points = calculateTimelineChartPoints(listOf(single))
        assertEquals(1, points.size)
        assertEquals(0f, points[0].elapsedDays, 0.001f)
        assertTrue(points[0].isMilestone)
    }

    @Test
    fun calculateTimelineChartPoints_multiplePhotos_calculatesAccurateElapsedDays() {
        val baseTime = 1700000000000L // arbitrary fixed base timestamp
        val oneDayMillis = 24L * 60L * 60L * 1000L

        val p1 = PhotoEntry(
            id = 1L,
            plantId = 10L,
            timestamp = baseTime,
            imageUri = "p1.jpg",
            dayNumber = 1,
            stage = GrowthStage.VEGETATIVE
        )
        val p2 = PhotoEntry(
            id = 2L,
            plantId = 10L,
            timestamp = baseTime + (3 * oneDayMillis),
            imageUri = "p2.jpg",
            dayNumber = 4,
            stage = GrowthStage.VEGETATIVE
        )
        val p3 = PhotoEntry(
            id = 3L,
            plantId = 10L,
            timestamp = baseTime + (6 * oneDayMillis),
            imageUri = "p3.jpg",
            dayNumber = 7,
            stage = GrowthStage.VEGETATIVE
        )
        val p4 = PhotoEntry(
            id = 4L,
            plantId = 10L,
            timestamp = baseTime + (13 * oneDayMillis),
            imageUri = "p4.jpg",
            dayNumber = 14,
            stage = GrowthStage.FLOWERING
        )

        val points = calculateTimelineChartPoints(listOf(p3, p1, p4, p2)) // deliberately unordered

        // Verify sorted chronologically
        assertEquals(4, points.size)
        assertEquals(1, points[0].photo.dayNumber)
        assertEquals(4, points[1].photo.dayNumber)
        assertEquals(7, points[2].photo.dayNumber)
        assertEquals(14, points[3].photo.dayNumber)

        // Verify elapsed days progression
        assertEquals(0f, points[0].elapsedDays, 0.05f)
        assertEquals(3f, points[1].elapsedDays, 0.05f)
        assertEquals(6f, points[2].elapsedDays, 0.05f)
        assertEquals(13f, points[3].elapsedDays, 0.05f)

        // Verify milestones (Day 1, Day 7, Day 14 are milestones; Day 4 is not)
        assertTrue(points[0].isMilestone) // Day 1
        assertFalse(points[1].isMilestone) // Day 4
        assertTrue(points[2].isMilestone) // Day 7
        assertTrue(points[3].isMilestone) // Day 14
    }

    /** Ensures Vault timeline Canvas points advance left-to-right in LTR and right-to-left in RTL. */
    @Test
    fun computeTimelinePointX_mirrorsHorizontallyInRtl() {
        val ltr0 = computeTimelinePointX(index = 0, pointCount = 4, paddingLeftPx = 20f, paddingRightPx = 20f, canvasWidthPx = 340f, isRtl = false)
        val ltr3 = computeTimelinePointX(index = 3, pointCount = 4, paddingLeftPx = 20f, paddingRightPx = 20f, canvasWidthPx = 340f, isRtl = false)
        assertEquals(20f, ltr0, 0.01f)
        assertEquals(320f, ltr3, 0.01f)

        val rtl0 = computeTimelinePointX(index = 0, pointCount = 4, paddingLeftPx = 20f, paddingRightPx = 20f, canvasWidthPx = 340f, isRtl = true)
        val rtl3 = computeTimelinePointX(index = 3, pointCount = 4, paddingLeftPx = 20f, paddingRightPx = 20f, canvasWidthPx = 340f, isRtl = true)
        assertEquals(320f, rtl0, 0.01f)
        assertEquals(20f, rtl3, 0.01f)
    }

    /** Ensures the M3 wavy photoperiod gauge sweeps right-to-left and places its stop dot on the left in RTL. */
    @Test
    fun computeWavyGaugeGeometry_sweepsRightToLeftAndFlipsStopDotInRtl() {
        val ltr = computeWavyGaugeGeometry(
            width = 400f,
            progress = 0.25f,
            strokeWidthPx = 8f,
            gapPx = 5f,
            stopDotRadiusPx = 3f,
            stopDotInsetPx = 4f,
            isRtl = false
        )
        assertFalse(ltr.isRtl)
        assertEquals(4f, ltr.waveOriginX, 0.01f)
        assertEquals(100f, ltr.waveTipX, 0.01f)
        assertEquals(393f, ltr.stopDotX, 0.01f)
        assertTrue(ltr.trackStartX < ltr.trackEndX)

        val rtl = computeWavyGaugeGeometry(
            width = 400f,
            progress = 0.25f,
            strokeWidthPx = 8f,
            gapPx = 5f,
            stopDotRadiusPx = 3f,
            stopDotInsetPx = 4f,
            isRtl = true
        )
        assertTrue(rtl.isRtl)
        assertEquals(396f, rtl.waveOriginX, 0.01f)
        assertEquals(300f, rtl.waveTipX, 0.01f)
        assertEquals(7f, rtl.stopDotX, 0.01f)
        assertTrue(rtl.trackStartX < rtl.trackEndX)
    }
}
