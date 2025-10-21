package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.CoursePage;
import utilities.BaseClass;

public class TC_CourseModesTest extends BaseClass {

    @Test
    public void verifyCourseModesFunctionality() throws InterruptedException {
        CoursePage cmp = new CoursePage(driver);

        // Step 1 – Verify Video Mode
        cmp.selectVideoMode();
        Thread.sleep(2000);
        Assert.assertTrue(cmp.isVideoVisible(), "❌ Video not visible!");
        System.out.println("✅ Video mode loaded successfully");

        // Step 2 – Verify Audio Mode
        cmp.selectAudioMode();
        Thread.sleep(2000);
        Assert.assertTrue(cmp.isAudioVisible(), "❌ Audio not visible!");
        System.out.println("✅ Audio mode loaded successfully");

        // Step 3 – Verify Podcast Mode
        cmp.selectPodcastMode();
        Thread.sleep(2000);
        Assert.assertTrue(cmp.getModules().size() > 0, "❌ No modules loaded for Podcast mode!");
        System.out.println("✅ Podcast mode modules loaded");

        // Step 4 – Verify E-book Mode
        cmp.selectEbookMode();
        Thread.sleep(2000);
        Assert.assertTrue(cmp.getModules().size() > 0, "❌ No modules loaded for Ebook mode!");
        System.out.println("✅ Ebook mode modules loaded");

        System.out.println("🎯 All learning modes validated successfully!");
    }
}
