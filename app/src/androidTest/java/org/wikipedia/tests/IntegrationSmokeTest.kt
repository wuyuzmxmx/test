package org.wikipedia.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.wikipedia.base.BaseTest
import org.wikipedia.main.MainActivity
import org.wikipedia.robots.SystemRobot

@LargeTest
@RunWith(AndroidJUnit4::class)
class IntegrationSmokeTest : BaseTest<MainActivity>(
    activityClass = MainActivity::class.java
) {
    private val systemRobot = SystemRobot()

    @Test
    fun appLaunchesWithoutCrashing() {
        systemRobot.clickOnSystemDialogWithText("Allow")
        device.waitForIdle()

        assertEquals(context.packageName, device.currentPackageName)
        assertTrue("Expected MainActivity to remain active.", !activity.isFinishing)
    }
}
